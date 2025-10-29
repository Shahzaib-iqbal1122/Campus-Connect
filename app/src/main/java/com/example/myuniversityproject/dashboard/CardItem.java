package com.example.myuniversityproject.dashboard;

public class CardItem {
    private String title;
    private int imageResource;

    public CardItem(int imageResource, String title) {
        this.title = title;
        this.imageResource = imageResource;

    }

    public String getTitle() {
        return title;
    }
    public int getImageResource() {
        return imageResource;
    }


}
