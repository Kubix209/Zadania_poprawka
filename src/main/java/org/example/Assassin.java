package org.example;

public class Assassin extends Hero {

    int criticalChance;

    public Assassin(String name, int energy, int criticalChance) {
        super(name, energy);
        this.criticalChance = criticalChance;
    }

    @Override
    public void useSkill() {
        System.out.println(name + " wykonuje cichy atak - (SZANSA NA KRYT) - " + criticalChance + " %");
    }

    @Override
    public String toString() {
        return super.toString() + " (SZANSA NA KRYT) " + criticalChance + " %";
    }
}
