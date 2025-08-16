package com.example.model;

import java.util.Scanner;

public class TraineeForm {
    private Scanner scanner;

    public TraineeForm(Scanner scanner) {
        this.scanner = scanner;
    }

    public String getId() {
        String id;
        while (true) {
            System.out.print("Enter Trainee ID: ");
            id = scanner.nextLine().trim();
            if (!id.isEmpty()) break;
            System.out.println("ID cannot be empty. Please try again!");
        }
        return id;
    }

   // chua set id
    public Trainee getTrainee() {
        Trainee t = new Trainee();


        while (true) {
            System.out.print("Enter Name: ");
            String name = scanner.nextLine().trim();
            if (t.setName(name)) break;
            System.out.println("Invalid name! Please try again.");
        }


        while (true) {
            System.out.print("Enter Gender (male/female): ");
            String gender = scanner.nextLine().trim();
            if (t.setGender(gender)) break;
            System.out.println("Invalid gender! Please try again.");
        }


        while (true) {
            System.out.print("Enter Age (>=6): ");
            try {
                byte age = Byte.parseByte(scanner.nextLine().trim());
                if (t.setAge(age)) break;
                else System.out.println("Age must be >= 6!");
            } catch (NumberFormatException e) {
                System.out.println("Invalid number, please enter again!");
            }
        }

        return t;
    }
}
