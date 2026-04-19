package org.example;

public class Zombie extends Enemy {

    int infectionLevel;

    public Zombie(String name, int health, int infectionLevel) {
        super(name, health);
        this.infectionLevel = infectionLevel;
    }

    @Override
    public void specialAttack() {
        System.out.println(name + " próbuje zarazić przeciwnika -  (SZANSA) - " + infectionLevel + " %");
    }
}
