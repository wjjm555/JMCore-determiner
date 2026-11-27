package com.wjjm.vehicle.determiner;

import org.junit.Test;

import static org.junit.Assert.*;

public class EncapsulationTest {

    private static class TestEncapsulation<T> extends Encapsulation<T> {

        TestEncapsulation(T value) {
            super(value);
        }

        TestEncapsulation() {
        }

        void setValue(T value) {
            set(value);
        }

        T getValue() {
            return get();
        }
    }

    @Test
    public void testConstructorSetsValue() {
        assertEquals(Integer.valueOf(5), new TestEncapsulation<>(5).getValue());
    }

    @Test
    public void testNoArgsConstructor() {
        assertNull(new TestEncapsulation<Integer>().getValue());
    }

    @Test
    public void testSetFiresListener() {
        TestEncapsulation<Integer> encapsulation = new TestEncapsulation<>(1);
        int[] count = {0};
        encapsulation.setListener(() -> count[0]++);
        encapsulation.setValue(2);
        assertEquals(1, count[0]);
        encapsulation.setValue(3);
        assertEquals(2, count[0]);
    }

    @Test
    public void testListenerReplace() {
        TestEncapsulation<Integer> encapsulation = new TestEncapsulation<>(1);
        int[] first = {0};
        int[] second = {0};
        encapsulation.setListener(() -> first[0]++);
        encapsulation.setListener(() -> second[0]++);
        encapsulation.setValue(2);
        assertEquals(0, first[0]);
        assertEquals(1, second[0]);
    }

    @Test
    public void testSetWithoutListenerDoesNotCrash() {
        TestEncapsulation<Integer> encapsulation = new TestEncapsulation<>();
        encapsulation.setValue(2);
        assertEquals(Integer.valueOf(2), encapsulation.getValue());
    }
}
