/*
Name: Frank Solomon
Date: 05/09/2026
Assignment: SDC230 Performance Assessment - Inheritance & Overriding
Description: Subclass representing a Cat that extends Animal and overrides printAnimal.
*/

public class Cat extends Animal {
    private String sound;

    public Cat(String name, int legs, String sound) {
        super(name, legs);
        this.sound = sound;
    }

    public String getSound() {
        return sound;
    }

    public void setSound(String sound) {
        this.sound = sound;
    }

    @Override
    public void printAnimal() {
        System.out.println("The Cat's name is " + getName() + ", it has " + getLegs() + " legs and is making a " + sound + " sound.");
    }
}