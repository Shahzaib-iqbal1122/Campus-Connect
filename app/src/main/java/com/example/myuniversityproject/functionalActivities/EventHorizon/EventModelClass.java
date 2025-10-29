package com.example.myuniversityproject.functionalActivities.EventHorizon;

import android.graphics.Bitmap;

public class EventModelClass {
    private String name;
    private String description;
    private String imagePath; // Store URI as String

    public EventModelClass(String name, String description, String imagePath) {
        this.name = name;
        this.description = description;
        this.imagePath = imagePath;
    }

    public String getName() {
        return name; }
    public String getDescription() {
        return description; }
    public String getImagePath() {
        return imagePath; }
}



