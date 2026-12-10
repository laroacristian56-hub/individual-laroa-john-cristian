package com.joysistvi.s12.discussion;

public class Main {
    public static void main(String[] args) {
        Laptop laptop = new Laptop(); //instantiating an object of laptop

        laptop.brand = "Lenovo";
        laptop.color = "Black";
        laptop.cpu = "Ryzen 5";
        laptop.ramInGb = 16;
        laptop.weightInKg = 1.2f;

        laptop.browse();
        laptop.editVideo();
        laptop.watchMovie();
        laptop.playGames();
        laptop.storeFiles();

        Laptop laptop2 = new Laptop();

        laptop2.brand = "Acer";
        laptop2.color = "Gray";
        laptop2.cpu = "i7";
        laptop2.ramInGb = 32;
        laptop2.weightInKg = 1.1f;

        laptop2.storeFiles();
        laptop2.playGames();
        laptop2.editVideo();

        Laptop laptop3 = new Laptop();

        laptop3.brand = "Samsung";
        laptop3.color = "White";
        laptop3.cpu = "i3";
        laptop3.ramInGb = 8;
        laptop3.weightInKg = 1.5f;
    }
}
