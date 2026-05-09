/*
Name: Frank Solomon
Date: 05/09/2026
Assignment: SDC230 Performance Assessment - Inheritance & Overriding
Description: Main application class that creates Animal and Cat objects and prints their properties.
*/

public class App {
    public static void main(String[] args) {
        System.out.println("Frank Solomon - Week 5 PA Inheritance and Overriding");
        System.out.println();

        Animal animal = new Animal("Roo", 2);
        Cat cat = new Cat("Fluffy", 4, "meow");

        animal.printAnimal();
        cat.printAnimal();

        animal.setName("Flipper");
        animal.setLegs(0);

        cat.setName("Garfield");
        cat.setLegs(4);
        cat.setSound("I'm HUNGRY");

        animal.printAnimal();
        cat.printAnimal();
    }
}