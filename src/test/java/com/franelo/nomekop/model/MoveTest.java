package com.franelo.nomekop.model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class MoveTest {

    @Test
    void createsValidPhysicalMove() {
        Move tackle = new Move("Tackle", Type.NORMAL, MoveCategory.PHYSICAL, 40, 100, 35);

        assertEquals("Tackle", tackle.getName());
        assertEquals(Type.NORMAL, tackle.getType());
        assertEquals(MoveCategory.PHYSICAL, tackle.getCategory());
        assertEquals(40, tackle.getPower());
        assertEquals(100, tackle.getAccuracy());
        assertEquals(35, tackle.getMaxPp());
    }

    @Test
    void createsValidStatusMoveWithZeroPower() {
        Move growl = new Move("Growl", Type.NORMAL, MoveCategory.STATUS, 0, 100, 40);

        assertEquals(0, growl.getPower());
    }

    @Test
    void throwsWhenNameIsNullOrBlank() {
        assertThrows(IllegalArgumentException.class,
                () -> new Move("", Type.NORMAL, MoveCategory.PHYSICAL, 40, 100, 35));
        assertThrows(IllegalArgumentException.class,
                () -> new Move("   ", Type.NORMAL, MoveCategory.PHYSICAL, 40, 100, 35));
        assertThrows(IllegalArgumentException.class,
                () -> new Move(null, Type.NORMAL, MoveCategory.PHYSICAL, 40, 100, 35));
    }

    @Test
    void throwsWhenTypeOrCategoryIsNull() {
        assertThrows(NullPointerException.class,
                () -> new Move("Tackle", null, MoveCategory.PHYSICAL, 40, 100, 35));
        assertThrows(NullPointerException.class,
                () -> new Move("Tackle", Type.NORMAL, null, 40, 100, 35));
    }

    @Test
    void throwsWhenPowerDoesNotMatchCategory() {
        assertThrows(IllegalArgumentException.class,
                () -> new Move("Tackle", Type.NORMAL, MoveCategory.PHYSICAL, 0, 100, 35));
        assertThrows(IllegalArgumentException.class,
                () -> new Move("Growl", Type.NORMAL, MoveCategory.STATUS, 20, 100, 40));
    }

    @Test
    void throwsWhenAccuracyOrMaxPpIsOutOfRange() {
        assertThrows(IllegalArgumentException.class,
                () -> new Move("Tackle", Type.NORMAL, MoveCategory.PHYSICAL, 40, -1, 35));
        assertThrows(IllegalArgumentException.class,
                () -> new Move("Tackle", Type.NORMAL, MoveCategory.PHYSICAL, 40, 101, 35));
        assertThrows(IllegalArgumentException.class,
                () -> new Move("Tackle", Type.NORMAL, MoveCategory.PHYSICAL, 40, 100, 0));
    }
}