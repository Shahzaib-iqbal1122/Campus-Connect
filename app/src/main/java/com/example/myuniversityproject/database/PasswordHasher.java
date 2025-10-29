package com.example.myuniversityproject.database;

import android.util.Log;

import org.mindrot.jbcrypt.BCrypt;

public class PasswordHasher {

    public static boolean checkPassword(String inputPassword, String storedHashedPassword) {
        try {
            return BCrypt.checkpw(inputPassword, storedHashedPassword);
        } catch (Exception e) {
            Log.e("PasswordHasher", "Error verifying password: " + e.getMessage());
            return false;
        }
    }
}
