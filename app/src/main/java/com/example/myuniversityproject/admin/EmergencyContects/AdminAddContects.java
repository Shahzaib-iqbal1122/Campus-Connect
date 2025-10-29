package com.example.myuniversityproject.admin.EmergencyContects;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.myuniversityproject.R;
import com.example.myuniversityproject.database.DatabaseHelper;

import java.util.Arrays;

public class AdminAddContects extends AppCompatActivity {

    private Spinner spinnerCategory;
    private EditText edtContactName, edtPhoneNumber, deleteEditText;
    private Button btnAddContact, btnUpdateContact, showAllContacts, btndelete;
    private DatabaseHelper dbHelper;


    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_admin_add_contects);

        spinnerCategory = findViewById(R.id.spinnerCategory);
        edtContactName = findViewById(R.id.edtContactName);
        edtPhoneNumber = findViewById(R.id.edtPhoneNumber);
        btnAddContact = findViewById(R.id.btnAddContact);
        btnUpdateContact = findViewById(R.id.btnUpdateContact);
        showAllContacts = findViewById(R.id.showAllContacts);
        deleteEditText = findViewById(R.id.deleteEditText);
        btndelete = findViewById(R.id.btndelete);

        dbHelper = new DatabaseHelper(this);

        btndelete.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String idText = deleteEditText.getText().toString().trim();

                if (!idText.isEmpty()) {
                    int id = Integer.parseInt(idText);
                    boolean isDeleted = dbHelper.deleteEmergencyContact(id);

                    if (isDeleted) {
                        Toast.makeText(AdminAddContects.this, "Contact Deleted Successfully!", Toast.LENGTH_SHORT).show();
                        deleteEditText.setText(""); // field clear kar do
                    } else {
                        Toast.makeText(AdminAddContects.this, "Failed to Delete Contact!", Toast.LENGTH_SHORT).show();
                    }
                } else {
                    Toast.makeText(AdminAddContects.this, "Please Enter a Valid ID", Toast.LENGTH_SHORT).show();
                }
            }
        });


        showAllContacts.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent i = new Intent(AdminAddContects.this, AdminShowContactsActivity.class);
                startActivity(i);
            }
        });

        // Set spinner data
        String[] categories = getResources().getStringArray(R.array.category_options); // Get categories from resources
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, categories);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerCategory.setAdapter(adapter); // Set the adapter to spinner

        // Add button click listener (insert data)
        btnAddContact.setOnClickListener(v -> {
            String category = spinnerCategory.getSelectedItem().toString(); // Category from Spinner
            String contactName = edtContactName.getText().toString(); // Contact name from EditText
            String phoneNumber = edtPhoneNumber.getText().toString(); // Phone number from EditText

            // Validation to check if fields are not empty
            if (contactName.isEmpty() || phoneNumber.isEmpty()) {
                Toast.makeText(AdminAddContects.this, "Please fill all fields", Toast.LENGTH_SHORT).show();
            } else {
                // Insert data into database
                boolean isInserted = dbHelper.insertEmergencyContact(category, contactName, phoneNumber);
                if (isInserted) {
                    Toast.makeText(AdminAddContects.this, "Contact Added Successfully", Toast.LENGTH_SHORT).show();
                    clearFields();  // Clear fields after successful insertion
                } else {
                    Toast.makeText(AdminAddContects.this, "Failed to Add Contact", Toast.LENGTH_SHORT).show();
                }
            }
        });

        // Update button click listener (update data)
        btnUpdateContact.setOnClickListener(v -> {
            String category = spinnerCategory.getSelectedItem().toString();
            String contactName = edtContactName.getText().toString();
            String phoneNumber = edtPhoneNumber.getText().toString();

            // You need to get the contactID here. For now, I'll assume you have a way to get it.
            int contactID = dbHelper.getContactID(contactName);  // Replace with your method to get contactID

            // Validation to check if fields are not empty
            if (contactName.isEmpty() || phoneNumber.isEmpty()) {
                Toast.makeText(AdminAddContects.this, "Please fill all fields", Toast.LENGTH_SHORT).show();
            } else {
                // Update contact in the database
                boolean isUpdated = dbHelper.updateEmergencyContact(contactID, category, contactName, phoneNumber);
                if (isUpdated) {
                    Toast.makeText(AdminAddContects.this, "Contact Updated Successfully", Toast.LENGTH_SHORT).show();
                    clearFields();  // Clear fields after successful update
                } else {
                    Toast.makeText(AdminAddContects.this, "Failed to Update Contact", Toast.LENGTH_SHORT).show();
                }
            }
        });
    }
    // Function to clear the EditText fields after adding or updating data
    private void clearFields() {
        edtContactName.setText("");
        edtPhoneNumber.setText("");
    }
}