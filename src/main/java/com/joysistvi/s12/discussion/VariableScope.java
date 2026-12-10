package com.joysistvi.s12.discussion;

public class VariableScope {
    // Why use an instance variable?
    // Instance variables are used in OOP to represent
    //the attributes of an object. Each object can store its own unique data.
    String name;// instance variable
    static int age = 10;
    public static void main(String[] args) {
        //instantiation Syntax
        //ClassName objectName = new Constructor ();
        VariableScope obj = new VariableScope();
        obj.name = "Winter";
        System.out.println(obj.name);

        System.out.println(age);

    }
    static void printAge(){
        VariableScope obj = new VariableScope();
        obj.name = "Fail";
        System.out.println(obj.name);
        System.out.println(age);
    }
}