package com.example.myuniversityproject.admin.AddUser.showAllUser;

public class UserModel {

    int id;
    String username;
    String email;

    public UserModel(int id, String username, String email) {
        this.id = id;
        this.username = username;
        this.email = email;
    }

    public int getId() {
        return id;
    }

    public String getUsername() {
        return username;
    }

    public String getEmail() {
        return email;
    }
}
