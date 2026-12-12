package com.joysistvi.s14.discussion;

public class Animal {
    String name;
    int ageInMonths;
    String breed;

    public Animal(String name, int ageInMonths) {
        this.name = name;
        this.ageInMonths = ageInMonths;
        this.breed = breed;
    }

    void eat() {
        System.out.println(name + " is eating");
    }

    void makeSound() {
        System.out.println(name + " make a sound");
    }


}
