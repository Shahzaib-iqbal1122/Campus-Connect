package com.example.myuniversityproject.admin.AddClub.UserJoinedClub;

public class StudentJoinedClubModelClass {

    private int clubId;
    private int userId;
    private String username;

    public StudentJoinedClubModelClass( int userId, String username,int clubId) {
        this.userId = userId;
        this.username = username;
        this.clubId = clubId;
    }

    public int getClubId() {
        return clubId;
    }

    public int getUserId() {
        return userId;
    }

    public String getUsername() {
        return username;
    }
}
