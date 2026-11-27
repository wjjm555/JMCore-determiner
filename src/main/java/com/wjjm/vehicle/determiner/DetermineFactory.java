package com.wjjm.vehicle.determiner;

import androidx.annotation.IntDef;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.Objects;

public abstract class DetermineFactory<I> {

    public static final int And = 0xA, Or = 0xB, Not = 0xC, ExclusiveOr = 0xD;

    public static final int Equal = 0xAA, Greater = 0xBB, Less = 0xCC, NotEqual = 0xDD, GreaterEqual = 0xEE, LessEqual = 0xFF;

    @IntDef({And, Or, Not, ExclusiveOr})
    @Retention(RetentionPolicy.SOURCE)
    public @interface LogicalType {
    }

    @IntDef({Equal, Greater, Less, NotEqual, GreaterEqual, LessEqual})
    @Retention(RetentionPolicy.SOURCE)
    public @interface CompareType {
    }


    public abstract DetermineBuilder<I> createBuilder();

    public abstract static class DetermineBuilder<I> {

        public abstract DetermineID logical(@LogicalType int logicalType, DetermineID... ids);

        public abstract DetermineID compare(@CompareType int compareType, Target<I> target);

        public abstract DetermineID compare(@CompareType int compareType, I target);

        public abstract Determine<I> build();


    }

    public static final class DetermineID {

        private final int value;
        private boolean available = true;

        public DetermineID(int value) {
            this.value = value;
        }

        public int value() {
            return value;
        }

        public boolean isAvailable() {
            return available;
        }

        void setAvailable(boolean available) {
            this.available = available;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) return true;
            if (o == null || getClass() != o.getClass()) return false;
            DetermineID that = (DetermineID) o;
            return value == that.value;
        }

        @Override
        public int hashCode() {
            return Objects.hash(value);
        }
    }
}
