package com.franelo.nomekop.model;

import java.util.EnumMap;
import java.util.Map;
import java.util.Objects;

public enum Type {
    FIRE,
    WATER,
    // STEEL,
    BUG,
    DRAGON,
    ELECTRIC,
    GHOST,
    // FAIRY,
    ICE,
    FIGHTING,
    NORMAL,
    GRASS,
    PSYCHIC,
    ROCK,
    // DARK,
    GROUND,
    POISON,
    FLYING;

    private static final Map<Type, Map<Type, Double>> TABLE = new EnumMap<>(Type.class);

    // Multipliers Define
    static {
        // STEEL (Acero)
        /*
         * define(STEEL, FAIRY, 2.0);
         * define(STEEL, ICE, 2.0);
         * define(STEEL, ROCK, 2.0);
         * define(STEEL, STEEL, 0.5);
         * define(STEEL, WATER, 0.5);
         * define(STEEL, ELECTRIC, 0.5);
         * define(STEEL, FIRE, 0.5);
         */
        // WATER (Agua)
        define(WATER, FIRE, 2.0);
        define(WATER, ROCK, 2.0);
        define(WATER, GROUND, 2.0);
        define(WATER, WATER, 0.5);
        define(WATER, DRAGON, 0.5);
        define(WATER, GRASS, 0.5);

        // BUG (Bicho)
        define(BUG, GRASS, 2.0);
        define(BUG, PSYCHIC, 2.0);
        // define(BUG, DARK, 2.0);
        // define(BUG, STEEL, 0.5);
        define(BUG, GHOST, 0.5);
        define(BUG, FIRE, 0.5);
        // define(BUG, FAIRY, 0.5);
        define(BUG, FIGHTING, 0.5);
        define(BUG, POISON, 0.5);
        define(BUG, FLYING, 0.5);

        // DRAGON (Dragón)
        define(DRAGON, DRAGON, 2.0);
        // define(DRAGON, STEEL, 0.5);
        // define(DRAGON, FAIRY, 0.0);

        // ELECTRIC (Eléctrico)
        define(ELECTRIC, WATER, 2.0);
        define(ELECTRIC, FLYING, 2.0);
        define(ELECTRIC, DRAGON, 0.5);
        define(ELECTRIC, ELECTRIC, 0.5);
        define(ELECTRIC, GRASS, 0.5);
        define(ELECTRIC, GROUND, 0.0);

        // GHOST (Fantasma)
        define(GHOST, GHOST, 2.0);
        define(GHOST, PSYCHIC, 2.0);
        // define(GHOST, DARK, 0.5);
        define(GHOST, NORMAL, 0.0);

        // FIRE (Fuego)
        // define(FIRE, STEEL, 2.0);
        define(FIRE, BUG, 2.0);
        define(FIRE, ICE, 2.0);
        define(FIRE, GRASS, 2.0);
        define(FIRE, WATER, 0.5);
        define(FIRE, DRAGON, 0.5);
        define(FIRE, FIRE, 0.5);
        define(FIRE, ROCK, 0.5);

        // FAIRY (Hada)
        // define(FAIRY, DRAGON, 2.0);
        // define(FAIRY, FIGHTING, 2.0);
        // define(FAIRY, DARK, 2.0);
        // define(FAIRY, STEEL, 0.5);
        // define(FAIRY, FIRE, 0.5);
        // define(FAIRY, POISON, 0.5);

        // ICE (Hielo)
        define(ICE, DRAGON, 2.0);
        define(ICE, GRASS, 2.0);
        define(ICE, GROUND, 2.0);
        define(ICE, FLYING, 2.0);
        // define(ICE, STEEL, 0.5);
        define(ICE, WATER, 0.5);
        define(ICE, FIRE, 0.5);
        define(ICE, ICE, 0.5);

        // FIGHTING (Lucha)
        // define(FIGHTING, STEEL, 2.0);
        define(FIGHTING, ICE, 2.0);
        define(FIGHTING, NORMAL, 2.0);
        define(FIGHTING, ROCK, 2.0);
        // define(FIGHTING, DARK, 2.0);
        define(FIGHTING, BUG, 0.5);
        // define(FIGHTING, FAIRY, 0.5);
        define(FIGHTING, PSYCHIC, 0.5);
        define(FIGHTING, POISON, 0.5);
        define(FIGHTING, FLYING, 0.5);
        define(FIGHTING, GHOST, 0.0);

        // NORMAL (Normal)
        // define(NORMAL, STEEL, 0.5);
        define(NORMAL, ROCK, 0.5);
        define(NORMAL, GHOST, 0.0);

        // GRASS (Planta)
        define(GRASS, WATER, 2.0);
        define(GRASS, ROCK, 2.0);
        define(GRASS, GROUND, 2.0);
        // define(GRASS, STEEL, 0.5);
        define(GRASS, BUG, 0.5);
        define(GRASS, DRAGON, 0.5);
        define(GRASS, FIRE, 0.5);
        define(GRASS, GRASS, 0.5);
        define(GRASS, POISON, 0.5);
        define(GRASS, FLYING, 0.5);

        // PSYCHIC (Psíquico)
        define(PSYCHIC, FIGHTING, 2.0);
        define(PSYCHIC, POISON, 2.0);
        // define(PSYCHIC, STEEL, 0.5);
        define(PSYCHIC, PSYCHIC, 0.5);
        // define(PSYCHIC, DARK, 0.0);

        // ROCK (Roca)
        define(ROCK, BUG, 2.0);
        define(ROCK, FIRE, 2.0);
        define(ROCK, ICE, 2.0);
        define(ROCK, FLYING, 2.0);
        // define(ROCK, STEEL, 0.5);
        define(ROCK, FIGHTING, 0.5);
        define(ROCK, GROUND, 0.5);

        // DARK (Siniestro)
        /*
         * define(DARK, GHOST, 2.0);
         * define(DARK, PSYCHIC, 2.0);
         * define(DARK, FAIRY, 0.5);
         * define(DARK, FIGHTING, 0.5);
         * define(DARK, DARK, 0.5);
         */

        // POISON (Veneno)
        // define(POISON, FAIRY, 2.0);
        define(POISON, GRASS, 2.0);
        define(POISON, GHOST, 0.5);
        define(POISON, ROCK, 0.5);
        define(POISON, GROUND, 0.5);
        define(POISON, POISON, 0.5);
        // define(POISON, STEEL, 0.0);
        // GROUND (Tierra)
        // define(GROUND, STEEL, 2.0);
        define(GROUND, ELECTRIC, 2.0);
        define(GROUND, FIRE, 2.0);
        define(GROUND, ROCK, 2.0);
        define(GROUND, POISON, 2.0);
        define(GROUND, BUG, 0.5);
        define(GROUND, GRASS, 0.5);
        define(GROUND, FLYING, 0.0);
        // FLYING (Volador)
        define(FLYING, BUG, 2.0);
        define(FLYING, FIGHTING, 2.0);
        define(FLYING, GRASS, 2.0);
        // define(FLYING, STEEL, 0.5);
        define(FLYING, ELECTRIC, 0.5);
        define(FLYING, ROCK, 0.5);
    }

    private static void define(Type attack, Type opponent, double multiplier) {
        TABLE.computeIfAbsent(attack, k -> new EnumMap<>(Type.class)).put(opponent, multiplier);
    }

    public double multiplierVs(Type opponent) {
        Objects.requireNonNull(opponent, "opponent must not be null");
        return TABLE.getOrDefault(this, Map.of()).getOrDefault(opponent, 1.0);
    }

    public double multiplierVs(Type firstType, Type secondType) {
        double multiplierFirstType = multiplierVs(firstType);
        if (multiplierFirstType == 0.0) {
            return 0.0;
        }

        if (secondType == null || secondType == firstType) {
            return multiplierFirstType;
        }
        double multiplierSecondType = multiplierVs(secondType);

        return multiplierSecondType == 0.0 ? 0.0 : multiplierSecondType * multiplierFirstType;

    }

}
