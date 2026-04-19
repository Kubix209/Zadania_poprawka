package org.example;

public abstract class Enemy {

    String name;
    int health;

    public Enemy(String name, int health) {
        this.name = name;
        this.health = health;

    }

    public void takeDamage(int damage) {
        if (damage >= health) {
            health = 0;
        } else {
            health -= damage;
        }
    }

    @Override
    public String toString() {
        return name + " punkty życia : " + health;
    }

    public abstract void specialAttack();


}
