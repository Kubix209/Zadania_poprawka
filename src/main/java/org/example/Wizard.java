package org.example;

public class Wizard extends Hero {

    int mana;

    public Wizard(String name, int energy, int mana) {
        super(name, energy);
        this.mana = mana;
    }

    @Override
    public void useSkill() {
        System.out.println(name + " rzuca czar - (ILOŚĆ MANY) - " + mana);
    }

    @Override
    public String toString() {
        return super.toString() + " (ILOŚĆ MANY) " + mana;
    }
}
