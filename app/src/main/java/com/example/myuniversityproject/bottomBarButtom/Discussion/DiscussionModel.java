package com.example.myuniversityproject.bottomBarButtom.Discussion;

public class DiscussionModel {
    private int id;
    private int userId;  // Change from String username to int userId
    private String discussionText;
    private String timestamp;

    public DiscussionModel(int id, int userId, String discussionText, String timestamp) {
        this.id = id;
        this.userId = userId;
        this.discussionText = discussionText;
        this.timestamp = timestamp;
    }

    public int getId() {
        return id;
    }

    public int getUserId() {   // Getter for userId
        return userId;
    }

    public String getDiscussionText() {
        return discussionText;
    }

    public String getTimestamp() {
        return timestamp;
    }
}
