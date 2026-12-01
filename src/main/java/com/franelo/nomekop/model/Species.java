package com.franelo.nomekop.model;

import java.util.Objects;

public class Species {
    private final int id;
    private final String name;
    private final Type type1;
    private final Type type2;
    private final Stats stats;

    public Species(int id, String name, Type type1, Stats stats) {
        this(id, name, type1, null, stats);
    }

    public Species(int id, String name, Type type1, Type type2, Stats stats) {
        if (id < 1) {
            throw new IllegalArgumentException("ID must be greater than 0");
        }
        this.id = id;
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("NAME must not be empty");
        }
        this.name = name.trim();

        this.type1 = Objects.requireNonNull(type1, "TYPE1 must be not null");
        if (type2 != null && type2 == type1) {
            throw new IllegalArgumentException("TYPE2 must be different from type1");
        }
        this.type2 = type2;

        this.stats = Objects.requireNonNull(stats, "STATS must be not null");
        ;
    }

    public int getId() {
        return id;
    }

    public Stats getStats() {
        return stats;
    }

    public String getName() {
        return name;
    }

    public Type getType1() {
        return type1;
    }

    public Type getType2() {
        return type2;
    }

}
