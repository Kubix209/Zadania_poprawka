package org.example;

public class IceSpell extends Spell {

    boolean slowEffect;

    public IceSpell(String name, int manaCost, boolean slowEffect) {
        super(name, manaCost);
        this.slowEffect = slowEffect;
    }

    @Override
    public void cast() {
        if (slowEffect) {
            System.out.println("Umiejętność : " + name + " spowalnia przeciwnika");
        } else {
            System.out.println("Umiejętność : " + name + " nie spowalnia przeciwnika");
        }
    }

    @Override
    public void cast(String target) {
        if (slowEffect) {
            System.out.println("Umiejętność : " + name + " spowalnia " + target);
        } else {
            System.out.println("Umiejętność : " + name + " nie spowalnia " + target);
        }
    }

    @Override
    public String toString() {
        String efektSpowolnienia;
        if (slowEffect) {
            efektSpowolnienia = "Czar nakłada efekt spowolnienia";
        } else {
            efektSpowolnienia = "Czar nie nakłada efektu spowolnienia";
        }

        return super.toString() + "\n" +
                "Efekt spowolnienia : " + efektSpowolnienia;
    }
}
