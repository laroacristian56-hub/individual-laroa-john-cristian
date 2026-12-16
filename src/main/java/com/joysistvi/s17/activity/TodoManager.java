package com.joysistvi.s17.activity;

import java.util.ArrayList;
import java.util.Scanner;

public class TodoManager {

    static Scanner scanner = new Scanner(System.in);
    static ArrayList<String> tasks = new ArrayList<>();

    public static void main(String[] args) {

        System.out.println("================================");
        System.out.println("        TODO LIST MANAGER        ");
        System.out.println("================================");

        int choice;

        do {
            showMenu();
            choice = getInput("Enter your choice: ");

            System.out.println();

            switch (choice) {
                case 1:
                    addTask();
                    break;

                case 2:
                    viewTasks();
                    break;

                case 3:
                    updateTask();
                    break;

                case 4:
                    removeTask();
                    break;

                case 5:
                    clearTasks();
                    break;

                case 0:
                    System.out.println("Exiting TodoManager. Goodbye!");
                    break;

                default:
                    System.out.println("Invalid choice. Please try again.");
                    break;
            }

            if (choice != 0) {
                System.out.println();
            }

        } while (choice != 0);

        scanner.close();
    }

    public static int getInput(String prompt) {

        while (true) {
            System.out.print(prompt);

            String input = scanner.nextLine().trim();

            try {
                return Integer.parseInt(input);

            } catch (NumberFormatException e) {
                System.out.println(
                        "Invalid Input. Please enter a number."
                );
            }
        }
    }

    public static void showMenu() {

        System.out.println();
        System.out.println("----------- MENU -----------");
        System.out.println("1. Add a task");
        System.out.println("2. View all tasks");
        System.out.println("3. Update a task");
        System.out.println("4. Remove a task");
        System.out.println("5. Clear all tasks");
        System.out.println("0. Exit");
        System.out.println("----------------------------");
    }

    public static void addTask() {

        System.out.println("--------- ADD TASK ---------");

        System.out.print("Enter task: ");
        String task = scanner.nextLine().trim();

        if (task.isEmpty()) {
            System.out.println("Task cannot be empty.");
            return;
        }

        tasks.add(task);

        System.out.println("Task added successfully.");
    }

    public static void viewTasks() {

        System.out.println("--------- YOUR TASKS ---------");

        if (tasks.isEmpty()) {
            System.out.println("No tasks yet.");
            return;
        }

        System.out.println("Total tasks: " + tasks.size());
        System.out.println();

        for (int i = 0; i < tasks.size(); i++) {
            System.out.println((i + 1) + ". " + tasks.get(i));
        }
    }

    public static void updateTask() {

        System.out.println("--------- UPDATE TASK ---------");

        if (tasks.isEmpty()) {
            System.out.println("No tasks yet.");
            return;
        }

        viewTasks();
        System.out.println();

        int taskNumber = getInput("Enter task number to update: ");

        if (taskNumber >= 1 && taskNumber <= tasks.size()) {

            System.out.print("Enter replacement task: ");
            String newTask = scanner.nextLine().trim();

            if (newTask.isEmpty()) {
                System.out.println("Task cannot be empty.");
                return;
            }

            tasks.set(taskNumber - 1, newTask);

            System.out.println("Task updated successfully.");

        } else {
            System.out.println("Invalid task number.");
        }
    }

    public static void removeTask() {

        System.out.println("--------- REMOVE TASK ---------");

        if (tasks.isEmpty()) {
            System.out.println("No tasks yet.");
            return;
        }

        viewTasks();
        System.out.println();

        int taskNumber = getInput("Enter task number to remove: ");

        if (taskNumber >= 1 && taskNumber <= tasks.size()) {

            String removedTask = tasks.remove(taskNumber - 1);

            System.out.println(
                    "Task removed: " + removedTask
            );

        } else {
            System.out.println("Invalid task number.");
        }
    }

    public static void clearTasks() {

        System.out.println("--------- CLEAR TASKS ---------");

        if (tasks.isEmpty()) {
            System.out.println("No tasks yet.");
            return;
        }

        tasks.clear();

        System.out.println("All tasks cleared successfully.");
    }
}