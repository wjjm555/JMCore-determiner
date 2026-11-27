package com.wjjm.vehicle.determiner;

import com.wjjm.vehicle.determiner.determinerimps.EqualDetermine;
import com.wjjm.vehicle.determiner.determinerimps.GreaterDetermine;
import com.wjjm.vehicle.determiner.determinerimps.GreaterOrEqualDetermine;
import com.wjjm.vehicle.determiner.determinerimps.LessDetermine;
import com.wjjm.vehicle.determiner.determinerimps.LessOrEqualDetermine;
import com.wjjm.vehicle.determiner.determinerimps.LogicalDetermine;
import com.wjjm.vehicle.determiner.determinerimps.NotEqualDetermine;
import com.wjjm.vehicle.determiner.exceptions.DetermineCreateException;
import com.wjjm.vehicle.determiner.logicalimps.AndLogical;
import com.wjjm.vehicle.determiner.logicalimps.ExclusiveOrLogical;
import com.wjjm.vehicle.determiner.logicalimps.NotLogical;
import com.wjjm.vehicle.determiner.logicalimps.OrLogical;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class DetermineNumberFactory extends DetermineFactory<Number> {

    private static class InnerInstance {
        private static final DetermineNumberFactory instance = new DetermineNumberFactory();
    }

    public static DetermineNumberFactory getInstance() {
        return InnerInstance.instance;
    }

    private DetermineNumberFactory() {

    }

    @Override
    public DetermineBuilder<Number> createBuilder() {
        return new DetermineNumberFactory.DetermineNumberBuilder();
    }

    private static final class DetermineNumberBuilder extends DetermineBuilder<Number> {

        private int id = 0;
        private final Map<DetermineID, Determine<Number>> map = new HashMap<>();

        private DetermineNumberBuilder() {

        }

        @Override
        public DetermineID logical(@LogicalType int logicalType, DetermineID... ids) {
            if (ids == null || ids.length == 0) {
                throw new IllegalArgumentException("ids must not be empty");
            }
            if (logicalType == Not && ids.length != 1) {
                throw new IllegalArgumentException("Not requires exactly 1 id");
            }
            Set<DetermineID> seen = new HashSet<>();
            for (DetermineID id : ids) {
                if (id == null || !id.isAvailable() || !map.containsKey(id) || !seen.add(id)) {
                    throw new IllegalArgumentException("id is invalid, already consumed or duplicated: " + id);
                }
            }

            Determine<Number>[] determines = new Determine[ids.length];
            for (int i = 0; i < ids.length; i++) {
                determines[i] = map.remove(ids[i]);
                ids[i].setAvailable(false);
            }

            Determine<Number> determine;
            switch (logicalType) {
                case And:
                    determine = new LogicalDetermine<>(new AndLogical<>(), determines);
                    break;
                case Or:
                    determine = new LogicalDetermine<>(new OrLogical<>(), determines);
                    break;
                case Not:
                    determine = new LogicalDetermine<>(new NotLogical<>(), determines);
                    break;
                case ExclusiveOr:
                    determine = new LogicalDetermine<>(new ExclusiveOrLogical<>(), determines);
                    break;
                default:
                    throw new IllegalArgumentException("unknown logicalType: " + logicalType);
            }

            DetermineID determineID = newID();
            map.put(determineID, determine);
            return determineID;
        }

        @Override
        public DetermineID compare(@CompareType int compareType, Target<Number> target) {
            if (target == null) {
                throw new IllegalArgumentException("target must not be null");
            }
            Determine<Number> determine;
            switch (compareType) {
                case Equal:
                    determine = new EqualDetermine(target);
                    break;
                case Greater:
                    determine = new GreaterDetermine(target);
                    break;
                case Less:
                    determine = new LessDetermine(target);
                    break;
                case NotEqual:
                    determine = new NotEqualDetermine(target);
                    break;
                case GreaterEqual:
                    determine = new GreaterOrEqualDetermine(target);
                    break;
                case LessEqual:
                    determine = new LessOrEqualDetermine(target);
                    break;
                default:
                    throw new IllegalArgumentException("unknown compareType: " + compareType);
            }
            DetermineID determineID = newID();
            map.put(determineID, determine);
            return determineID;
        }

        @Override
        public DetermineID compare(@CompareType int compareType, Number target) {
            if (target == null) {
                throw new IllegalArgumentException("target must not be null");
            }
            return compare(compareType, new Target<>(target));
        }

        @Override
        public Determine<Number> build() {
            if (map.size() == 1) {
                Determine<Number> determine = map.values().toArray(new Determine[1])[0];
                reset();
                determine.transmissionListener();
                return determine;
            }
            throw new DetermineCreateException();
        }

        private void reset() {
            id = 0;
            map.clear();
        }

        private DetermineID newID() {
            return new DetermineID(id++);
        }
    }


}
