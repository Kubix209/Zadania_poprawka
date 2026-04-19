package org.example;

public class GameCharacter {

    String name;
    int level;
    int health;

    public GameCharacter(String name, int level, int health) {
        this.name = name;
        this.level = level;
        this.health = health;
    }

    public void attack() {
        System.out.println(name + " atakuje");
    }

    public void takeDamage(int damage) {

        if (damage <= health) {
            health -= damage;
            System.out.println("Postać otrzymała " + damage + " obrażeń. Pozostałe punkty życia = " + health);
        }
        else {
            health = 0;
            System.out.println("Postać otrzymała " + damage + " obrażeń. CLICK FOR RESPAWN");
        }
    }

    @Override
    public String toString() {
        return "Nazwa postaci : " + name + "\n" +
                "Level postaci : " + level + "\n" +
                "Punkty życia postaci : " + health;
    }


}
