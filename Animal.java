/*
Name: Frank Solomon
Date: 05/09/2026
Assignment: SDC230 Performance Assessment - Inheritance & Overriding
Description: Superclass representing an Animal with name and legs properties.
*/

public class Animal {
    private String name;
    private int legs;

    public Animal(String name, int legs) {
        this.name = name;
        this.legs = legs;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getLegs() {
        return legs;
    }

    public void setLegs(int legs) {
        this.legs = legs;
    }

    public void printAnimal() {
        System.out.println("The Animal's name is " + name + " and it has " + legs + " legs.");
    }
}