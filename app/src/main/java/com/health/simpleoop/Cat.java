package com.health.simpleoop;

public class Cat extends Pet {

    public Cat(String name) {
        super(name);
    }

    @Override
    public String makeSound() {
        return getName() + " purrs: Meow~";
    }
    // Note: Cat does not override play(), so it will naturally inherit Pet's default play method.
}