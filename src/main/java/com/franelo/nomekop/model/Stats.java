package com.franelo.nomekop.model;

public class Stats {
    private final int hp, attack, defense, specialAttack, specialDefense, speed;

    public Stats(int hp, int attack, int defense, int specialAttack, int specialDefense, int speed) {
        if (hp <= 0) {
            throw new IllegalArgumentException("HP must be greater than 0");
        }
        this.hp = hp;
        if (attack <= 0) {
            throw new IllegalArgumentException("ATTACK must be greater than 0");
        }
        this.attack = attack;
        if (defense <= 0) {
            throw new IllegalArgumentException("DEFENSE must be greater than 0");
        }
        this.defense = defense;
        if (specialAttack <= 0) {
            throw new IllegalArgumentException("SPECIAL ATTACK must be greater than 0");
        }
        this.specialAttack = specialAttack;
        if (specialDefense <= 0) {
            throw new IllegalArgumentException("SPECIAL DEFENSE must be greater than 0");
        }
        this.specialDefense = specialDefense;
        if (speed <= 0) {
            throw new IllegalArgumentException("SPEED must be greater than 0");
        }
        this.speed = speed;
    }

    public int getHp() {
        return hp;
    }

    public int getAttack() {
        return attack;
    }

    public int getDefense() {
        return defense;
    }

    public int getSpecialAttack() {
        return specialAttack;
    }

    public int getSpecialDefense() {
        return specialDefense;
    }

    public int getSpeed() {
        return speed;
    }

}
