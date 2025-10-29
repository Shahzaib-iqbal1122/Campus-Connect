package com.example.myuniversityproject.admin.Faculty.showAllFaculty;

public class FacultyModelClass {
    int userId;
    String Professor;

    public FacultyModelClass(int userId, String professor) {
        this.userId = userId;
        Professor = professor;
    }

    public int getUserId() {
        return userId;
    }

    public String getProfessor() {
        return Professor;
    }
}
