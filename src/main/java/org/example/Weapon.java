package org.example;

public class Weapon extends Item {
    int damage;

    public Weapon(String name, int weight, int damage) {
        super(name, weight);
        this.damage = damage;
    }

    @Override
    public void use() {
        System.out.println(name + " zadaje obrażenia równe " + damage);
    }


}
