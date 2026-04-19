package org.example;

public class Mage {

    String name;
    int mana;

    public Mage(String name, int mana) {
        this.name = name;
        this.mana = mana;
    }

    public void castSpell(Spell spell) {
        System.out.println(name + " rzuca zaklęcie " + spell);
    }

    public void castSpell(Spell spell, String target) {
        System.out.println(name + " rzuca zaklęcie " + spell + "\n" +
                "W cel : " + target);
    }

    @Override
    public String toString() {
        return "Postać : " + name + "\n" +
                "Ilość many : " + mana;
    }


}
