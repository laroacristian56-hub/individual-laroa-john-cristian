package com.joysistvi.s17.discussion;

import java.sql.SQLOutput;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;

public class ArrayListCars {

    public static void main(String[] args) {
        List<String> cars = new ArrayList<>();
        cars.add("BMW");
        cars.add("Tesla");
        cars.add("Toyota");

        Collections.shuffle(cars);
        cars.forEach(System.out::println);
    }

}
