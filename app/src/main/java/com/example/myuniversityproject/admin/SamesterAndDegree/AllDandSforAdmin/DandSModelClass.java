package com.example.myuniversityproject.admin.SamesterAndDegree.AllDandSforAdmin;

public class DandSModelClass {
    int id;
    String username;
    String Degree;
    String Semester;

    public DandSModelClass(int id, String username, String degree, String semester) {
        this.id = id;
        this.username = username;
        Degree = degree;
        Semester = semester;
    }

    public int getId() {
        return id;
    }

    public String getUsername() {
        return username;
    }

    public String getDegree() {
        return Degree;
    }

    public String getSemester() {
        return Semester;
    }
}
