package org.example;

public abstract class Hero {

    String name;
    int energy;

    public Hero(String name, int energy) {
        this.name = name;
        this.energy = energy;
    }

    public void rest() {
        energy += 10;
    }

    @Override
    public String toString() {
        return name + " ilość energii : " + energy;
    }

    public abstract void useSkill();
}
