package com.example.myuniversityproject.functionalActivities.Emergency;

import android.graphics.Typeface;
import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

import com.example.myuniversityproject.R;
import com.example.myuniversityproject.database.DatabaseHelper;

import java.util.List;

public class Emergency extends AppCompatActivity {

    private DatabaseHelper dbHelper;
    private LinearLayout emergencyDropdown, healthDropdown, adminDropdown;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_emergency);

        dbHelper = new DatabaseHelper(this);

        // Bind views to layout
        emergencyDropdown = findViewById(R.id.EmergencyDropdown);
        healthDropdown = findViewById(R.id.healthDropdown);
        adminDropdown = findViewById(R.id.administrativeDropdown);

        TextView emergencyText = findViewById(R.id.Emergency_text);
        TextView healthText = findViewById(R.id.healthservices);
        TextView adminText = findViewById(R.id.administrativeoffices);

        // Toggle the dropdown visibility based on category click
        emergencyText.setOnClickListener(v -> toggleDropdown("Emergency Services"));
        healthText.setOnClickListener(v -> toggleDropdown("Health Services"));
        adminText.setOnClickListener(v -> toggleDropdown("Administrative Offices"));
    }

    // This method toggles the visibility of the dropdown based on the selected category
    private void toggleDropdown(String category) {
        // Fetch contacts by category from the database
        List<String> contacts = dbHelper.getContactsByCategory(category);

        // Clear existing data
//        emergencyDropdown.removeAllViews();
//        healthDropdown.removeAllViews();
//        adminDropdown.removeAllViews();

        // Populate the appropriate dropdown
        LinearLayout selectedDropdown = null;
        switch (category) {
            case "Emergency Services":
                selectedDropdown = emergencyDropdown;
                break;
            case "Health Services":
                selectedDropdown = healthDropdown;
                break;
            case "Administrative Offices":
                selectedDropdown = adminDropdown;
                break;
        }

        if (selectedDropdown.getVisibility() == View.VISIBLE) {
            // If it's already visible, we hide it
            selectedDropdown.setVisibility(View.GONE);
        } else {
            // Clear the previous data from the selected dropdown
            selectedDropdown.removeAllViews();

            // Add new data
            for (String contact : contacts) {
                // Create a new TextView for each contact
                TextView contactText = new TextView(this);

                // Set the contact text
                contactText.setText(contact);

                // Apply padding for spacing inside the text view
                contactText.setPadding(20, 15, 20, 15); // Top, Left, Right, Bottom padding

                // Set text size for better visibility
                contactText.setTextSize(18);

                // Set the text to bold
                contactText.setTypeface(null, Typeface.BOLD);

                // Set text color
                contactText.setTextColor(getResources().getColor(R.color.black));

                // Set background color with rounded corners (ensure this drawable is defined in your resources)
                contactText.setBackground(getResources().getDrawable(R.drawable.rounded_corners));

                // Set margin between each item to prevent them from sticking together
                LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(
                        LinearLayout.LayoutParams.MATCH_PARENT,
                        LinearLayout.LayoutParams.WRAP_CONTENT);
                params.setMargins(0, 10, 0, 10); // Top and Bottom margin

                contactText.setLayoutParams(params);

                // Add the contact TextView to the selected dropdown container
                selectedDropdown.addView(contactText);
            }

            // Make the selected dropdown visible
            selectedDropdown.setVisibility(View.VISIBLE);
        }

    }
}