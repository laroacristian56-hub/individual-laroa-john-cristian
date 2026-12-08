package com.joysistvi.s11.activity;

public class MathMethods_Activity {

    public static void main(String[] args) {

        System.out.println("=======================================");
        System.out.println("------JAVA MATH METHODS ACTIVITY-------");
        System.out.println("=======================================");

        // Math.abs()
        // Finds the positive difference between two floor numbers.
        int currentFloor = 2;
        int targetFloor = 7;
        int floorDifference = Math.abs(currentFloor - targetFloor);

        System.out.println("\n1. ELEVATOR FLOOR DIFFERENCE");
        System.out.println("Current Floor: " + currentFloor);
        System.out.println("Target Floor: " + targetFloor);
        System.out.println("Floors Apart: " + floorDifference);


        // Math.max()
        // Finds which phone has the higher battery percentage.
        int phone1Battery = 45;
        int phone2Battery = 78;

        System.out.println("\n2. HIGHEST PHONE BATTERY");
        System.out.println("Phone 1 Battery: " + phone1Battery + "%");
        System.out.println("Phone 2 Battery: " + phone2Battery + "%");
        System.out.println("Higher Battery: "
                + Math.max(phone1Battery, phone2Battery) + "%");


        // Math.min()
        // Finds the shorter estimated download time.
        double file1Time = 4.5;
        double file2Time = 2.8;

        System.out.println("\n3. SHORTEST DOWNLOAD TIME");
        System.out.println("File 1 Download: " + file1Time + " seconds");
        System.out.println("File 2 Download: " + file2Time + " seconds");
        System.out.println("Shortest Time: "
                + Math.min(file1Time, file2Time) + " seconds");


        // Math.ceil()
        // Rounds up to provide a charging station for every group of devices.
        int devices = 17;
        int devicesPerStation = 4;
        double stationsNeeded =
                Math.ceil((double) devices / devicesPerStation);

        System.out.println("\n7. CHARGING STATIONS NEEDED");
        System.out.println("Number of Devices: " + devices);
        System.out.println("Devices Per Station: " + devicesPerStation);
        System.out.println("Stations Needed: " + (int) stationsNeeded);


        // Math.random()
        // Generates a random whole number from 1 to 10.
        int raffleNumber = (int) (Math.random() * 10) + 1;

        System.out.println("\n9. RAFFLE NUMBER");
        System.out.println("Your Raffle Number: " + raffleNumber);


        System.out.println("\n======================================");
        System.out.println("-----------END OF MATH METHODS----------");
        System.out.println("========================================");
    }
}