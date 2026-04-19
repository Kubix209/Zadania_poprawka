package org.example;

public class Archer extends GameCharacter {

    int arrows;

    public Archer(String name, int level, int health, int arrows) {
        super(name, level, health);
        this.arrows = arrows;
    }

    @Override
    public void attack() {

        if (arrows > 0) {
            arrows--;
            System.out.println(name + " strzela z łuku");
        } else {
            System.out.println(name + " nie ma strzał");
        }

    }

    @Override
    public String toString() {
        return super.toString() + "\n" +
                "Ilość strzał : " + arrows;
    }


}
