package org.example;

public class Knight extends Hero {

    int shieldPower;

    public Knight(String name, int energy, int shieldPower) {
        super(name, energy);
        this.shieldPower = shieldPower;
    }

    @Override
    public void useSkill() {
        System.out.println(name + " używa tarczy - (MOC TARCZY) - " + shieldPower + " %");
    }

    @Override
    public String toString() {
        return super.toString() + " (MOC TARCZY) " + shieldPower + " %";
    }
}
