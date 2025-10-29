package com.example.myuniversityproject.admin.AcdemicSchdule.showallAcademic;

public class AcademicModelClass {

    int userId;
    String courseCodes;
    String days;
    String times;

    public AcademicModelClass(int userId, String courseCodes, String days, String times) {
        this.userId = userId;
        this.courseCodes = courseCodes;
        this.days = days;
        this.times = times;
    }

    public int getUserId() {
        return userId;
    }

    public String getCourseCodes() {
        return courseCodes;
    }

    public String getDays() {
        return days;
    }

    public String getTimes() {
        return times;
    }
}
