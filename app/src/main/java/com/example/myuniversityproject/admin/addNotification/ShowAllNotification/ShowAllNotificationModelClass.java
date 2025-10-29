package com.example.myuniversityproject.admin.addNotification.ShowAllNotification;

public class ShowAllNotificationModelClass {

    int NotifyId;
    String NotifyName;

    String NotifyDes;

    public ShowAllNotificationModelClass(int notifyId, String notifyName, String notifyDes) {
        NotifyId = notifyId;
        NotifyName = notifyName;
        NotifyDes = notifyDes;
    }

    public int getNotifyId() {
        return NotifyId;
    }

    public String getNotifyName() {
        return NotifyName;
    }

    public String getNotifyDes() {
        return NotifyDes;
    }
}
