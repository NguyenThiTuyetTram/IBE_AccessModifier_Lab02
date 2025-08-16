package com.example.model;

import java.util.Scanner;

public class TraineeManagement {
    private TraineeForm traineeForm;
    private Scanner scanner;
    private Trainee[] listOfTrainees;
    private byte count;


    public TraineeManagement() {
        scanner = new Scanner(System.in);
        traineeForm = new TraineeForm(scanner);
        listOfTrainees = new Trainee[100];
        count = 0;
    }


    public void addTrainee() {
        if (count >= listOfTrainees.length) {
            System.out.println("List is full, cannot add more trainees.");
            return;
        }

        String id = traineeForm.getId();

        // check dupticate id
        if (findTraineeById(id) != null) {
            System.out.println("This ID already exists! Try again.");
            return;
        }

        Trainee t = traineeForm.getTrainee();
        t.setId(id); // set ID vào trainee

        listOfTrainees[count++] = t;
        System.out.println("Trainee added successfully!");
    }


    public void displayAllTrainees() {
        if (count == 0) {
            System.out.println("No trainees to display.");
            return;
        }
        for (int i = 0; i < count; i++) {
            System.out.println(listOfTrainees[i]);
        }
    }


    public Trainee findTraineeById(String id) {
        for (int i = 0; i < count; i++) {
            if (listOfTrainees[i].getId().equalsIgnoreCase(id)) {
                return listOfTrainees[i];
            }
        }
        return null;
    }


    public Trainee[] findTraineeByName(String name) {
        int foundCount = 0;
        Trainee[] temp = new Trainee[count];

        for (int i = 0; i < count; i++) {
            if (listOfTrainees[i].getName().equalsIgnoreCase(name)) {
                temp[foundCount++] = listOfTrainees[i];
            }
        }

        if (foundCount == 0) return new Trainee[0];

        // copy sang mảng mới vừa đủ size
        Trainee[] result = new Trainee[foundCount];
        System.arraycopy(temp, 0, result, 0, foundCount);
        return result;
    }

    public void updateTrainee(String id, Trainee newTrainee) {
        Trainee existing = findTraineeById(id);
        if (existing != null) {
            // Giữ nguyên ID, chỉ update các field khác
            existing.setName(newTrainee.getName());
            existing.setGender(newTrainee.getGender());
            existing.setAge(newTrainee.getAge());
            System.out.println("Trainee updated successfully!");
        } else {
            System.out.println("Trainee with ID " + id + " not found.");
        }
    }

    // Menu
    public void menu() {
        while (true) {
            System.out.println("\n=== Training Management Menu ===");
            System.out.println("1. Add Trainee");
            System.out.println("2. Display All Trainees");
            System.out.println("3. Find Trainee by ID");
            System.out.println("4. Find Trainee by Name");
            System.out.println("5. Update Trainee");
            System.out.println("0. Exit");
            System.out.print("Choose: ");

            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1":
                    addTrainee();
                    break;
                case "2":
                    displayAllTrainees();
                    break;
                case "3":
                    System.out.print("Enter ID to search: ");
                    String id = scanner.nextLine().trim();
                    Trainee t = findTraineeById(id);
                    System.out.println(t != null ? t : "Not found!");
                    break;
                case "4":
                    System.out.print("Enter Name to search: ");
                    String name = scanner.nextLine().trim();
                    Trainee[] trainees = findTraineeByName(name);
                    if (trainees.length == 0) {
                        System.out.println("No trainee found.");
                    } else {
                        for (Trainee tr : trainees) {
                            System.out.println(tr);
                        }
                    }
                    break;
                case "5":
                    System.out.print("Enter ID to update: ");
                    String updateId = scanner.nextLine().trim();
                    Trainee newT = traineeForm.getTrainee(); // nhập thông tin mới
                    updateTrainee(updateId, newT);
                    break;
                case "0":
                    System.out.println("Exiting program...");
                    return;
                default:
                    System.out.println("Invalid choice!");
            }
        }
    }

    // main
    public static void main(String[] args) {
        TraineeManagement tm = new TraineeManagement();
        tm.menu();
    }
}
