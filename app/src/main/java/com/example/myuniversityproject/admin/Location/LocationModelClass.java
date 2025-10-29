package com.example.myuniversityproject.admin.Location;

public class LocationModelClass {

    int id;
    String name;
    Double latitude ;
    Double longitude;

    public LocationModelClass(int id, String name, Double latitude, Double longitude) {
        this.id = id;
        this.name = name;
        this.latitude = latitude;
        this.longitude = longitude;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public Double getLatitude() {
        return latitude;
    }

    public Double getLongitude() {
        return longitude;
    }
}
