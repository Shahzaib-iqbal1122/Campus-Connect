package com.example.myuniversityproject.functionalActivities.ClubSpahre;

public class UserActivityModelClass {
    private int id;
    private int userId;
    private int activityId;

    public UserActivityModelClass(int id, int userId, int activityId) {
        this.id = id;
        this.userId = userId;
        this.activityId = activityId;
    }

    // Getters and Setters
    public int getId() {
        return id;
    }
    public void setId(int id) {
        this.id = id;
    }

    public int getUserId() {
        return userId;
    }
    public void setUserId(int userId) {
        this.userId = userId;
    }

    public int getActivityId() {
        return activityId;
    }
    public void setActivityId(int activityId) {
        this.activityId = activityId;
    }
}
