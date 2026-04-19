package org.example;

public class Main {
    public static void main(String[] args) {

        Warrior wojBody = new Warrior("InsaneWarrior", 50, 1500, 300);
        Archer ninjaArch = new Archer("SickArcher", 45, 900, 10);

        System.out.println("ZADANIE 1");

        System.out.println();
        wojBody.attack();
        wojBody.attack();

        System.out.println();

        ninjaArch.attack();
        ninjaArch.attack();

        System.out.println();

        wojBody.takeDamage(5009);
        ninjaArch.takeDamage(100);

        System.out.println();

        System.out.println(wojBody);

        System.out.println();

        System.out.println(ninjaArch);

        System.out.println();
        System.out.println();
        System.out.println();

        System.out.println("ZADANIE 2");

        Weapon miecz = new Weapon("Szeroki miecz", 10, 100);
        Weapon sztylet = new Weapon("Krótki sztylet", 3, 30);
        Weapon topór = new Weapon("Olbrzymi topór", 25, 250);

        Potion miksturaS = new Potion("Mała mikstura", 1, 50);
        Potion miksturaM = new Potion("Średnia mikstura", 2, 100);
        Potion miksturaXL = new Potion("Duża mikstura", 3, 200);

        Item[] ekwipunek = {miecz, sztylet, topór, miksturaM, miksturaS, miksturaXL};

        for (Item rzecz : ekwipunek) {
            rzecz.use();
            System.out.println(rzecz);
        }

        System.out.println();
        System.out.println();
        System.out.println();

        System.out.println("ZADANIE 3");

        Mage szaman = new Mage("Szaman Smok", 100);

        FireSpell kulaOgnia = new FireSpell("kulaOgnia", 10, 100);
        IceSpell deszczLodu = new IceSpell("deszczLodu", 5, true);

        szaman.castSpell(kulaOgnia);

        System.out.println();

        szaman.castSpell(deszczLodu, "Ork");

        System.out.println();

        System.out.println(szaman);

        System.out.println();

        System.out.println(kulaOgnia);

        System.out.println();

        System.out.println(deszczLodu);






        System.out.println();
        System.out.println();
        System.out.println("ZADANIE 4");
        System.out.println();

        Zombie lowEnemyMoob = new Zombie("Zarażony zombie", 100, 50);
        Dragon highEnemyMoob = new Dragon("Czerwony smok", 1000, 500);

        lowEnemyMoob.specialAttack();
        highEnemyMoob.specialAttack();

        lowEnemyMoob.takeDamage(50);
        highEnemyMoob.takeDamage(999);

        System.out.println();
        System.out.println(lowEnemyMoob);
        System.out.println(highEnemyMoob);

        Enemy[] wrogowie = {lowEnemyMoob, highEnemyMoob};

        for (Enemy wrog : wrogowie) {
            wrog.specialAttack();
        }


        System.out.println();
        System.out.println();


        System.out.println("ZADANIE 5");
        System.out.println();

        Knight rycerz = new Knight("Królewski rycerz", 50, 40);
        Wizard czarodziej = new Wizard("Królewski czarodziej", 50, 100);
        Assassin skrytobójca = new Assassin("Królewski skrytobójca", 50, 20);

        rycerz.useSkill();
        czarodziej.useSkill();
        skrytobójca.useSkill();

        System.out.println();

        rycerz.rest();
        czarodziej.rest();
        skrytobójca.rest();

        System.out.println();

        System.out.println(rycerz);
        System.out.println(czarodziej);
        System.out.println(skrytobójca);

        System.out.println();

        Hero[] krolewskaZgraja = {rycerz, czarodziej, skrytobójca};

        for (Hero bohater : krolewskaZgraja) {
            bohater.useSkill();
        }













    }

}