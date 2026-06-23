package com.health.simpleoop;

public class Pet {
    private String name;
    protected int energy; // protected means child classes can access it directly

    public Pet(String name) {
        this.name = name;
        this.energy = 100;
    }

    public String getName() {
        return name;
    }

    public String makeSound() {
        return name + " makes a generic pet sound.";
    }

    public String play() {
        if (energy >= 20) {
            energy -= 20;
            return name + " played! Energy: " + energy + "%";
        } else {
            return name + " is too tired. Needs sleep!";
        }
    }

    public void sleep() {
        this.energy = 100;
    }
}