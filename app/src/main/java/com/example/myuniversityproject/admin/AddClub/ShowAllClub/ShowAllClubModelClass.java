package com.example.myuniversityproject.admin.AddClub.ShowAllClub;

public class ShowAllClubModelClass {
    private int clubId;
    private String clubName;
    private String clubDescription;

    public ShowAllClubModelClass(int clubId, String clubName, String clubDescription) {
        this.clubId = clubId;
        this.clubName = clubName;
        this.clubDescription = clubDescription;
    }

    public int getClubId() {
        return clubId;
    }

    public String getClubName() {
        return clubName;
    }

    public String getClubDescription() {
        return clubDescription;
    }
}

