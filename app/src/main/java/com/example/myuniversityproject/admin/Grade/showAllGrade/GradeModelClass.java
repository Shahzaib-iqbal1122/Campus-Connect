package com.example.myuniversityproject.admin.Grade.showAllGrade;

public class GradeModelClass {
    int userId ;
    String CourseCode;
    String Grades;

    public GradeModelClass(int userId, String courseCode, String grades) {
        this.userId = userId;
        CourseCode = courseCode;
        Grades = grades;
    }

    public int getUserId() {
        return userId;
    }

    public String getCourseCode() {
        return CourseCode;
    }

    public String getGrades() {
        return Grades;
    }
}
