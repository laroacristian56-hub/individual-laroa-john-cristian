package com.joysistvi.s17.discussion;

import javax.management.relation.Role;

public class Main {
    enum Role {
        TRAINEE,
        TRAINER,
        ADMIN
    }
    public static void main(String[] args) {
        //Invoke an enum values
       // System.out.println(Day.SUNDAY);
       // System.out.println(Role.TRAINEE);

        for (Role role : Role.values()) {
            System.out.println(role);
        }

        /*int role = 0;
        if (role == 1) {
            System.out.println("TRAINEE");
        } else if (role == 2) {
            System.out.println("ADMIN");
        } else if (role == 3) {
            System.out.println("TRAINER");
        } else {
            System.out.println("Invalid Credentials");
        }
        */

    }
}
