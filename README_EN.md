# JMCore · determiner

[中文](README.md) | English

## 1. Series Introduction

**JMCore** is a series of open-source framework libraries for Android / Java, unified under the `com.wjjm.vehicle` namespace, all released under the Apache License 2.0. Each module in the series has a single responsibility and low coupling, and can be referenced independently as needed.

| Module | Description |
| --- | --- |
| ipccompat | Cross-process communication framework, wraps AIDL/Binder with bidirectional sync, async and callback calls |
| log | Logging framework (logcat + disk persistence, derived from orhanobut/logger, Apache-2.0) |
| datacenter | Data center, cross-process data storage based on ContentProvider + Room |
| https | Network wrapper, unified HTTP/HTTPS client based on OkHttp + Retrofit |
| process | Rule and executor framework (InputRule / Actuator) |
| **determiner** (this repo) | Condition evaluation framework (Compare / Determine) |
| filter | Filter framework |
| test | Test annotation framework |

See each repository for the other modules. Development environment: Android Studio, minimum **Android 7.0 (API 24) and above**.

## 2. Framework Introduction

determiner provides rule-tree construction and evaluation:

- **Rule tree** — leaf nodes are `Compare` (numeric comparison), internal nodes are `Logical` (AND / OR / NOT / XOR); the whole tree is wrapped in a `Determine` and produces a verdict from a single `Source` input
- **Precise numeric comparison** — Number comparison is decimal-based (BigDecimal): `9007199254740993L` vs `9007199254740992L` is not swallowed by double precision, `10000000000L == 1.0E10` holds; NaN equals NaN and NaN is the greatest value, ±Infinity order normally
- **Automatic re-evaluation** — after binding a `Determine` to a `Source`, any change of the `Source` / `Target` value triggers re-evaluation of the whole tree and the merged result is delivered through `DetermineListener`
- **Factory construction** — assemble rule trees by ID via the `DetermineNumberFactory` builder; invalid, reused IDs, wrong Not arity, etc. throw `IllegalArgumentException` immediately at assembly time
- Built-in comparisons: `Equal` `Greater` `Less` `NotEqual` `GreaterEqual` `LessEqual`; built-in logicals: `And` `Or` `Not` `ExclusiveOr`

## 3. API

### 1. Core Abstractions

```java
public abstract class Determine<I> {
    public final boolean determine(Source<I> i);       // one-shot evaluation, no wiring
    public abstract boolean determine();               // subclass implements evaluation
    public abstract void transmissionListener();       // subclass implements listener propagation

    public final void bindSource(I i);                 // bind data source (auto-listens to changes)
    public final void bindSource(Source<I> i);
    public final void setDetermineListener(DetermineListener listener);
}

public interface DetermineListener {
    void onDetermine(boolean determine);               // called when the verdict changes
}

public abstract class Compare<I> {                     // leaf node: comparison
    public abstract boolean compare(Source<I> source);
}

public abstract class Logical<I> {                     // internal node: logical operation
    public abstract boolean logical(Source<I> source, Determine<I>... determines);
}
```

### 2. Building a Rule Tree with the Factory

```java
// get the singleton factory and create a builder
DetermineBuilder<Number> builder = DetermineNumberFactory.getInstance().createBuilder();

// create leaf (comparison) nodes, returns an ID
DetermineID speedOk = builder.compare(DetermineFactory.GreaterEqual, 60);

// combine with logical nodes; IDs are consumed (cannot be reused)
DetermineID speedAlert = builder.compare(DetermineFactory.Less, 30);
DetermineID speedWarn = builder.logical(DetermineFactory.Or, speedOk, speedAlert);

// build requires exactly 1 root node, otherwise DetermineCreateException
Determine<Number> determine = builder.build();
```

```java
// one-shot evaluation
boolean result = determine.determine(new Source<>(80));

// or bind a data source: value changes re-evaluate automatically and callback
determine.bindSource(new Source<>(80));
determine.setDetermineListener(result -> Log.i("determiner", "result:" + result));
```

### 3. Constants and Built-in Implementations

- Comparison type constants (`DetermineFactory`): `Equal` `Greater` `Less` `NotEqual` `GreaterEqual` `LessEqual`
- Logical type constants (`DetermineFactory`): `And` `Or` `Not` `ExclusiveOr` (Not takes exactly 1 input)
- Built-in Determines: `EqualDetermine` `GreaterDetermine` `LessDetermine` `NotEqualDetermine` `GreaterOrEqualDetermine` `LessOrEqualDetermine` (package `determinerimps`)
- Built-in Logicals: `AndLogical` `OrLogical` `NotLogical` `ExclusiveOrLogical` (package `logicalimps`)

## 4. Notes

1. **The framework does not throw at runtime**, but illegal assembly parameters throw `IllegalArgumentException` immediately (unknown types, null / duplicated / consumed IDs, Not arity other than 1, etc.) to surface programming errors early.
2. After a failed `build()` (multiple root nodes), **the builder state is preserved**; combine the roots with `logical()` and build again.
3. After a successful `build()`, the builder resets and can be reused for the next tree; `DetermineID` is only valid within its builder.
4. Empty-input semantics: `And` is always true, `Or` is always false, `ExclusiveOr` is always false, `Not` is always false.
5. `determine(Source)` is a one-shot evaluation and does **not** establish listening; use `bindSource` for automatic re-evaluation.
6. Number comparison is decimal-exact: big integers, scientific notation and mixed float/double compare by decimal value; NaN equals NaN and NaN is greater than any number.
7. For custom types, extend `DetermineFactory<I>` to implement your own factory, or extend `Determine` / `Compare` / `Logical` directly to assemble rule trees.

## 5. Usage

### Gradle

```groovy
dependencies {
    implementation 'com.github.wjjm555:JMCore-determiner:1.0.0'
}
```

The repository must include:

```groovy
repositories {
    maven { url 'https://jitpack.io' }
}
```

## 6. License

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
