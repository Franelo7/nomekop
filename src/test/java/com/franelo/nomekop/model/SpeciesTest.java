package com.franelo.nomekop.model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class SpeciesTest {

    private final Stats sampleStats = new Stats(45, 49, 49, 65, 65, 45);

    @Test
    void createsValidSingleTypeSpecies() {
        Species charmander = new Species(4, "Charmander", Type.FIRE, sampleStats);

        assertEquals(4, charmander.getId());
        assertEquals("Charmander", charmander.getName());
        assertEquals(Type.FIRE, charmander.getType1());
        assertNull(charmander.getType2());
        assertEquals(sampleStats, charmander.getStats());
    }

    @Test
    void createsValidDualTypeSpecies() {
        Species bulbasaur = new Species(1, "Bulbasaur", Type.GRASS, Type.POISON, sampleStats);

        assertEquals(1, bulbasaur.getId());
        assertEquals("Bulbasaur", bulbasaur.getName());
        assertEquals(Type.GRASS, bulbasaur.getType1());
        assertEquals(Type.POISON, bulbasaur.getType2());
        assertEquals(sampleStats, bulbasaur.getStats());
    }

    @Test
    void throwsWhenIdIsLessThanOne() {
        assertThrows(IllegalArgumentException.class,
                () -> new Species(0, "MissingNo", Type.NORMAL, sampleStats));
        assertThrows(IllegalArgumentException.class,
                () -> new Species(-3, "Invalid", Type.NORMAL, sampleStats));
    }

    @Test
    void throwsWhenNameIsNullOrBlank() {
        assertThrows(IllegalArgumentException.class,
                () -> new Species(1, null, Type.GRASS, sampleStats));
        assertThrows(IllegalArgumentException.class,
                () -> new Species(1, "", Type.GRASS, sampleStats));
        assertThrows(IllegalArgumentException.class,
                () -> new Species(1, "   ", Type.GRASS, sampleStats));
    }

    @Test
    void throwsWhenRequiredFieldsAreNull() {
        assertThrows(NullPointerException.class,
                () -> new Species(1, "Bulbasaur", null, sampleStats));
        assertThrows(NullPointerException.class,
                () -> new Species(1, "Bulbasaur", Type.GRASS, null));
    }

    @Test
    void throwsWhenType2EqualsType1() {
        assertThrows(IllegalArgumentException.class,
                () -> new Species(25, "Pikachu", Type.ELECTRIC, Type.ELECTRIC, sampleStats));
    }
}