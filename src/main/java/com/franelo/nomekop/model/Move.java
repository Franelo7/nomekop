package com.franelo.nomekop.model;

import java.util.Objects;

public class Move {
    private final String name;
    private final Type type;
    private final MoveCategory category;
    private final int power;
    private final int accuracy;
    private final int maxPp;

    public Move(String name, Type type, MoveCategory category, int power, int accuracy, int maxPp) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("name must not be empty");
        }
        this.name = name.trim();
        this.type = Objects.requireNonNull(type, "type must not be null");
        this.category = Objects.requireNonNull(category, "category must be not null");
        if (category == MoveCategory.STATUS) {
            if (power != 0) {
                throw new IllegalArgumentException("STATUS moves must have power 0");
            }
            this.power = 0;
        } else {
            if (power <= 0) {
                throw new IllegalArgumentException("Power must be greater than 0");
            } else {
                this.power = power;
            }
        }
        if (accuracy < 0 || accuracy > 100) {
            throw new IllegalArgumentException("Accuracy range 0-100");
        }
        if (maxPp <= 0) {
            throw new IllegalArgumentException("maxPp must greater than 0");
        }

        this.accuracy = accuracy;
        this.maxPp = maxPp;
    }

    public String getName() {
        return name;
    }

    public Type getType() {
        return type;
    }

    public MoveCategory getCategory() {
        return category;
    }

    public int getPower() {
        return power;
    }

    public int getAccuracy() {
        return accuracy;
    }

    public int getMaxPp() {
        return maxPp;
    }
}
