package com.franelo.nomekop.model;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

public class TypeTest {

    @Nested
    @DisplayName("SingleTypeVS")
    class SingleTypeVs {
        @Test
        void superEffective() {
            assertEquals(2.0, Type.WATER.multiplierVs(Type.FIRE));
        }

        @Test
        void notVeryEffective() {
            assertEquals(0.5, Type.WATER.multiplierVs(Type.GRASS));
        }

        @Test
        void noEffect() {
            assertEquals(0.0, Type.ELECTRIC.multiplierVs(Type.GROUND));
        }

        @Test
        void neutralWhenNotDefined() {
            assertEquals(1.0, Type.FIRE.multiplierVs(Type.ELECTRIC));
        }

        @Test
        void nullOpponentThrows() {
            assertThrows(NullPointerException.class, () -> Type.FIRE.multiplierVs(null));
        }
    }

    @Nested
    @DisplayName("DualTypeVS")
    class DualTypeVs {
        @Test
        void doubleWeakness() {
            assertEquals(4.0, Type.WATER.multiplierVs(Type.ROCK, Type.GROUND));
        }

        @Test
        void weaknessAndResistance() {
            assertEquals(1.0, Type.FIRE.multiplierVs(Type.GRASS, Type.WATER));
        }

        @Test
        void doubleResistance() {
            assertEquals(0.25, Type.GRASS.multiplierVs(Type.FIRE, Type.FLYING));
        }

        @Test
        void immunityInSecondType() {
            assertEquals(0.0, Type.ELECTRIC.multiplierVs(Type.WATER, Type.GROUND));
        }

        @Test
        void immunityInFirstType() {
            assertEquals(0.0, Type.NORMAL.multiplierVs(Type.GHOST, Type.WATER));
        }

        @Test
        void nullSecondaryType() {
            assertEquals(2.0, Type.WATER.multiplierVs(Type.FIRE, null));
        }

        @Test
        void duplicateTypeNotStacked() {
            assertEquals(0.5, Type.FIRE.multiplierVs(Type.FIRE, Type.FIRE));
        }

        @Test
        void nullPrimaryTypeThrows() {
            assertThrows(NullPointerException.class, () -> Type.WATER.multiplierVs(null, Type.FIRE));
        }
    }
}