package org.example;

public class Mage {

    String name;
    int mana;

    public Mage(String name, int mana) {
        this.name = name;
        this.mana = mana;
    }

    public void castSpell(Spell spell) {
        spell.cast();
    }

    public void castSpell(Spell spell, String target) {
        spell.cast(target);

    }

    @Override
    public String toString() {
        return "Postać : " + name + "\n" +
                "Ilość many : " + mana;
    }


}
