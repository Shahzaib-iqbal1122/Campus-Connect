package com.example.myuniversityproject.admin.Admin.showallAdmin;

public class AdminModelClass {
    int id;
    String email;

    public AdminModelClass(int id, String email) {
        this.id = id;
        this.email = email;
    }

    public int getId() {
        return id;
    }

    public String getEmail() {
        return email;
    }
}
