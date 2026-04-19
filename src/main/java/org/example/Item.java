package org.example;

public class Item {

    String name;
    int weight;

    public Item(String name, int weight) {
        this.name = name;
        this.weight = weight;
    }

    public void use() {
        System.out.println("Przedmiot został użyty");
    }

    @Override
    public String toString() {
        return "Nazwa przedmiotu : " + name + "\n" +
                "Waga przedmiotu : " + weight;
    }


}
