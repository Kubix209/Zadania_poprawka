package org.example;

public class Warrior extends GameCharacter {
    int armor;

    public Warrior(String name, int level, int health, int armor) {
        super(name, level, health);
        this.armor = armor;
    }

    @Override
    public void attack() {
        System.out.println(name + " atakuje mieczem");
    }

    @Override
    public String toString() {
        return super.toString() + "\n" +
                "Ilość pancerza : " + armor;
    }


}
