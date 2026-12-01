package com.franelo.nomekop.model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class StatsTest {

    @Test
    void createsValidStats() {
        Stats stats = new Stats(45, 49, 49, 65, 65, 45);

        assertEquals(45, stats.getHp());
        assertEquals(49, stats.getAttack());
        assertEquals(49, stats.getDefense());
        assertEquals(65, stats.getSpecialAttack());
        assertEquals(65, stats.getSpecialDefense());
        assertEquals(45, stats.getSpeed());
    }

    @Test
    void throwsWhenAnyStatIsZeroOrNegative() {
        assertThrows(IllegalArgumentException.class,
                () -> new Stats(0, 49, 49, 65, 65, 45));
        assertThrows(IllegalArgumentException.class,
                () -> new Stats(45, -1, 49, 65, 65, 45));
        assertThrows(IllegalArgumentException.class,
                () -> new Stats(45, 49, 0, 65, 65, 45));
        assertThrows(IllegalArgumentException.class,
                () -> new Stats(45, 49, 49, -5, 65, 45));
        assertThrows(IllegalArgumentException.class,
                () -> new Stats(45, 49, 49, 65, 0, 45));
        assertThrows(IllegalArgumentException.class,
                () -> new Stats(45, 49, 49, 65, 65, -1));
    }
}