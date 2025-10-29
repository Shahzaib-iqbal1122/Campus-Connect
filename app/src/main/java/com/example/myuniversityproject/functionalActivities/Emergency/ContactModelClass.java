package com.example.myuniversityproject.functionalActivities.Emergency;

public class ContactModelClass {
    private String category;
    private String contactName;
    private String phoneNumber;

    public ContactModelClass(String category, String contactName, String phoneNumber) {
        this.category = category;
        this.contactName = contactName;
        this.phoneNumber = phoneNumber;
    }

    // Getters
    public String getCategory() {
        return category;
    }

    public String getContactName() {
        return contactName;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }
}
