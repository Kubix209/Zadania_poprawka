package org.example;

public class Dragon extends Enemy {

    int firePower;

    public Dragon(String name, int health, int firePower) {
        super(name, health);
        this.firePower = firePower;
    }

    @Override
    public void specialAttack() {
        System.out.println(name + " zionie ogniem - (SIŁA OGNIA) - " + firePower);
    }


}
