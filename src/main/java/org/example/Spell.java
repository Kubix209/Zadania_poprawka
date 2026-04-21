package org.example;

public class Spell {

    String name;
    int manaCost;

    public Spell(String name, int manaCost) {
        this.name = name;
        this.manaCost = manaCost;
    }

    public void cast() {
        System.out.println("Zaklęcie zostało rzucone");
    }

    public void cast(String target) {
        System.out.println("Zaklęcie zostało rzucone");
    }

    @Override
    public String toString() {
        return name + "\n" +
                "Koszt many : " + manaCost;
    }
}
