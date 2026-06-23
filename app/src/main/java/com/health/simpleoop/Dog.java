package com.health.simpleoop;

public class Dog extends Pet {

    public Dog(String name) {
        super(name); // Passes the name up to the parent constructor
    }

    @Override
    public String makeSound() {
        return getName() + " barks: Woof! Woof!";
    }

    @Override
    public String play() {
        if (energy >= 30) {
            energy -= 30; // Dogs run faster, burn more energy
            return getName() + " chased a ball! Energy: " + energy + "%";
        } else {
            return getName() + " is whining... too tired to play.";
        }
    }
}
