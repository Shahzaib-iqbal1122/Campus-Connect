package com.example.myuniversityproject.admin.Discussion;

public class DiscussionModel {
    private int discussionId;
    private int userId;
    private String discussionText;
    private String timestamp;

    public DiscussionModel(int discussionId, int userId, String discussionText, String timestamp) {
        this.discussionId = discussionId;
        this.userId = userId;
        this.discussionText = discussionText;
        this.timestamp = timestamp;
    }

    public int getDiscussionId() { return discussionId; }
    public int getUserId() { return userId; }
    public String getDiscussionText() { return discussionText; }
    public String getTimestamp() { return timestamp; }
}
