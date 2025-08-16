package com.example.model;

public class Trainee {
    private String id;
    private String name;
    private String gender;
    private byte age;

    public String getId() {
        return id;
    }

 // id not null
    public boolean setId(String id) {
        if (id != null && !id.trim().isEmpty()) {
            this.id = id.trim();
            return true;
        }
        return false;
    }

    public String getName() {
        return name;
    }


    public boolean setName(String name) {
        if (name != null && !name.trim().isEmpty()) {
            this.name = name.trim();
            return true;
        }
        return false;
    }

    public String getGender() {
        return gender;
    }


    public boolean setGender(String gender) {
        if (gender != null &&
                (gender.equalsIgnoreCase("male") || gender.equalsIgnoreCase("female"))) {
            this.gender = gender.substring(0,1).toUpperCase() + gender.substring(1).toLowerCase();
            return true;
        }
        return false;
    }

    public byte getAge() {
        return age;
    }


    public boolean setAge(byte age) {
        if (age >= 6) {
            this.age = age;
            return true;
        }
        return false;
    }

    @Override
    public String toString() {
        return String.format("Trainee[ID=%s, Name=%s, Gender=%s, Age=%d]", id, name, gender, age);
    }
}
