package org.example;

public class Potion extends Item {

    int healAmount;

    public Potion(String name, int weight, int healAmount) {
        super(name, weight);
        this.healAmount = healAmount;

    }

    @Override
    public void use() {
        System.out.println(name + " leczy " + healAmount + " punktów zdrowia");
    }


}
