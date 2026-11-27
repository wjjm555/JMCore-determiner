# JMCore · determiner

[English](README_EN.md) | 中文

## 一、系列介绍

**JMCore** 是一系列面向 Android / Java 的开源框架库,统一使用 `com.wjjm.vehicle` 命名空间,全部采用 Apache License 2.0 协议发布。系列内模块职责单一、低耦合,可按需单独引用。

| 模块 | 说明 |
| --- | --- |
| ipccompat | 跨进程通信框架,封装 AIDL/Binder,提供双向同步、异步、回调调用 |
| log | 日志框架(logcat + 磁盘落盘,源自 orhanobut/logger,Apache-2.0) |
| datacenter | 数据中心,基于 ContentProvider + Room 的跨进程数据存储 |
| https | 网络封装,基于 OkHttp + Retrofit 的统一 HTTP/HTTPS 客户端 |
| process | 规则与执行器框架(InputRule / Actuator) |
| **determiner**(本仓库) | 条件判定框架(Compare / Determine) |
| filter | 过滤器框架 |
| test | 测试注解框架 |

其余模块的介绍与文档见各自仓库。本仓库开发环境:Android Studio,最低支持 **Android 7.0(API 24)及以上**。

## 二、框架介绍

determiner 提供规则树的构建与求值能力,特点如下:

- **规则树** —— 叶子节点为 `Compare`(数值比较),内部节点为 `Logical`(与 / 或 / 非 / 异或),整棵树封装为一个 `Determine`,输入一次 `Source` 即得判定结果
- **精确数值比较** —— Number 比较基于十进制数值(BigDecimal),`9007199254740993L` 与 `9007199254740992L` 不会被 double 精度吞掉,`10000000000L == 1.0E10` 成立;NaN 与 NaN 相等且 NaN 最大,±Infinity 正常排序
- **自动重算** —— 将 `Determine` 绑定到 `Source` 后,`Source` / `Target` 的值变化会自动触发整棵树重算,并通过 `DetermineListener` 回调合并后的结果
- **工厂构建** —— 通过 `DetermineNumberFactory` 的 Builder 用 ID 组装规则树,ID 非法、重复使用、Not 元数错误等在装配期立即抛 `IllegalArgumentException`
- 内置比较:`Equal` `Greater` `Less` `NotEqual` `GreaterEqual` `LessEqual`;内置逻辑:`And` `Or` `Not` `ExclusiveOr`

## 三、API

### 1. 基础抽象

```java
public abstract class Determine<I> {
    public final boolean determine(Source<I> i);       // 一次性求值,不接线
    public abstract boolean determine();               // 子类实现求值逻辑
    public abstract void transmissionListener();       // 子类实现监听器传播

    public final void bindSource(I i);                 // 绑定数据源(自动监听变化)
    public final void bindSource(Source<I> i);
    public final void setDetermineListener(DetermineListener listener);
}

public interface DetermineListener {
    void onDetermine(boolean determine);               // 判定结果变化时回调
}

public abstract class Compare<I> {                     // 叶子节点:比较
    public abstract boolean compare(Source<I> source);
}

public abstract class Logical<I> {                     // 内部节点:逻辑运算
    public abstract boolean logical(Source<I> source, Determine<I>... determines);
}
```

### 2. 工厂构建规则树

```java
// 获取单例工厂并创建 Builder
DetermineBuilder<Number> builder = DetermineNumberFactory.getInstance().createBuilder();

// 创建叶子(比较)节点,返回 ID
DetermineID speedOk = builder.compare(DetermineFactory.GreaterEqual, 60);

// 用逻辑节点组合,ID 会被消费(不能重复使用)
DetermineID speedAlert = builder.compare(DetermineFactory.Less, 30);
DetermineID speedWarn = builder.logical(DetermineFactory.Or, speedOk, speedAlert);

// build 要求恰好 1 个根节点,否则抛 DetermineCreateException
Determine<Number> determine = builder.build();
```

```java
// 一次性求值
boolean result = determine.determine(new Source<>(80));

// 或绑定数据源,值变化自动重算并回调
determine.bindSource(new Source<>(80));
determine.setDetermineListener(result -> Log.i("determiner", "result:" + result));
```

### 3. 常量与内置实现

- 比较类型常量(`DetermineFactory`):`Equal` `Greater` `Less` `NotEqual` `GreaterEqual` `LessEqual`
- 逻辑类型常量(`DetermineFactory`):`And` `Or` `Not` `ExclusiveOr`(Not 恰好 1 个输入)
- 内置 Determine:`EqualDetermine` `GreaterDetermine` `LessDetermine` `NotEqualDetermine` `GreaterOrEqualDetermine` `LessOrEqualDetermine`(位于 `determinerimps` 包)
- 内置 Logical:`AndLogical` `OrLogical` `NotLogical` `ExclusiveOrLogical`(位于 `logicalimps` 包)

## 四、注意事项

1. **框架运行时不抛异常**,但装配期参数非法会立即抛 `IllegalArgumentException`(未知类型、ID 为 null / 重复 / 已消费、Not 元数不为 1 等),属于编程错误提前暴露。
2. `build()` 失败(多个根节点)时 **Builder 状态保留**,可以继续用 `logical()` 把根节点组合起来再 build。
3. `build()` 成功后 Builder 重置,可复用于构建下一棵树;`DetermineID` 仅在对应 Builder 内有效。
4. 空输入语义:`And` 恒 true、`Or` 恒 false、`ExclusiveOr` 恒 false、`Not` 恒 false。
5. `determine(Source)` 是一次性求值,**不会**建立监听关系;需要自动重算请使用 `bindSource`。
6. Number 比较为十进制精确比较:大整数、科学计数法、float/double 混合均按十进制数值判断;NaN 与 NaN 视为相等且 NaN 大于任何数。
7. 自定义类型可继承 `DetermineFactory<I>` 实现自己的工厂,或直接继承 `Determine` / `Compare` / `Logical` 组装规则树。

## 五、使用

### Gradle

```groovy
dependencies {
    implementation 'com.github.wjjm555:JMCore-determiner:1.0.0'
}
```

仓库需包含:

```groovy
repositories {
    maven { url 'https://jitpack.io' }
}
```

## 六、License

```
Copyright 2026 WJJM

Licensed under the Apache License, Version 2.0 (the "License");
you may not use this file except in compliance with the License.
You may obtain a copy of the License at

    http://www.apache.org/licenses/LICENSE-2.0

Unless required by applicable law or agreed to in writing, software
distributed under the License is distributed on an "AS IS" BASIS,
WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
See the License for the specific language governing permissions and
limitations under the License.
```
