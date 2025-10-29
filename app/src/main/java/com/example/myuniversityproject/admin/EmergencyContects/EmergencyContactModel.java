package com.example.myuniversityproject.admin.EmergencyContects;

public class EmergencyContactModel {

     int id;
    String category;
    String title;
    String number;

    public EmergencyContactModel(int id, String category, String title, String number) {
        this.id = id;
        this.category = category;
        this.title = title;
        this.number = number;
    }

    public int getId() {
        return id;
    }

    public String getCategory() {
        return category;
    }

    public String getTitle() {
        return title;
    }

    public String getNumber() {
        return number;
    }
}
