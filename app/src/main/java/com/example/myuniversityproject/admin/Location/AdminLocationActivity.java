package com.example.myuniversityproject.admin.Location;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.myuniversityproject.R;
import com.example.myuniversityproject.database.DatabaseHelper;

public class AdminLocationActivity extends AppCompatActivity {

    EditText editTextLocationName, editTextLatitude, editTextLongitude, editTextDelete;
    Button buttonAddLocation,buttonDelete, ShowAllLocation;
    DatabaseHelper dbHelper; // apni database helper class ka object

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_admin_location);

        editTextLocationName = findViewById(R.id.editTextLocationName);
        editTextLatitude = findViewById(R.id.editTextLatitude);
        editTextLongitude = findViewById(R.id.editTextLongitude);
        buttonAddLocation = findViewById(R.id.buttonAddLocation);
        editTextDelete = findViewById(R.id.editTextDelete);
        buttonDelete = findViewById(R.id.buttonDelete);
        ShowAllLocation = findViewById(R.id.ShowAllLocation);

        dbHelper = new DatabaseHelper(this);

        ShowAllLocation.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent i = new Intent(AdminLocationActivity.this, ShowAllLocation.class );
                startActivity(i);
            }
        });

        buttonAddLocation.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String name = editTextLocationName.getText().toString();
                double latitude = Double.parseDouble(editTextLatitude.getText().toString());
                double longitude = Double.parseDouble(editTextLongitude.getText().toString());

                dbHelper.insertLocation(name, latitude, longitude); // Insert function call

                Toast.makeText(AdminLocationActivity.this, "Location Added", Toast.LENGTH_SHORT).show();

                // Clear fields
                editTextLocationName.setText("");
                editTextLatitude.setText("");
                editTextLongitude.setText("");
            }
        });


        buttonDelete.setOnClickListener(v -> {
            String idText = editTextDelete.getText().toString().trim();

            if (!idText.isEmpty()) {
                int id = Integer.parseInt(idText);

                boolean deleted = dbHelper.deleteLocationId(id);

                if (deleted) {
                    Toast.makeText(AdminLocationActivity.this, "Location Id deleted successfully", Toast.LENGTH_SHORT).show();
                    editTextDelete.setText(""); // ✅ Input clear kar dena
                } else {
                    Toast.makeText(AdminLocationActivity.this, "No location found with this ID", Toast.LENGTH_SHORT).show();
                }
            } else {
                Toast.makeText(AdminLocationActivity.this, "Please enter an ID", Toast.LENGTH_SHORT).show();
            }
        });



    }
}