package org.example;

public class FireSpell extends Spell {

    int fireDamage;

    public FireSpell(String name, int manaCost, int fireDamage) {
        super(name, manaCost);
        this.fireDamage = fireDamage;
    }

    @Override
    public void cast() {
        System.out.println("Umiejętność : " + name + " obrażenia od ognia : " + fireDamage);
    }

    @Override
    public void cast(String target) {
        System.out.println("Umiejętność : " + name + " obrażenia od ognia : " + fireDamage + " cel " + target);
    }

    @Override
    public String toString() {
        return super.toString() + "\n" +
                "Obrażenia od ognia : " + fireDamage;
    }


}
