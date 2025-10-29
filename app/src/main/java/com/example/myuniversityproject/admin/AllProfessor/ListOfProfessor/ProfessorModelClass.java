package com.example.myuniversityproject.admin.AllProfessor.ListOfProfessor;

public class ProfessorModelClass {
    int Id;
    String ProfessorName;
    String Department;
    int SemesterNo; // new field

    public ProfessorModelClass(int id, String professorName, String department, int semesterNo) {
        Id = id;
        ProfessorName = professorName;
        Department = department;
        SemesterNo = semesterNo;
    }

    public int getId() {
        return Id;
    }

    public String getProfessorName() {
        return ProfessorName;
    }

    public String getDepartment() {
        return Department;
    }

    public int getSemesterNo() {
        return SemesterNo;
    }
}
