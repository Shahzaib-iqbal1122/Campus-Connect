package com.example.myuniversityproject.admin.addNotification;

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
import com.example.myuniversityproject.admin.addNotification.ShowAllNotification.ShowAllNotificationForAdmin;
import com.example.myuniversityproject.database.DatabaseHelper;

public class addNotification extends AppCompatActivity {

    private Button btnAddNotification,btnDeleteNotification, btnshowNotify;
    private EditText NotificationName,NotificationDescription,NotificationIdToDelete;

    private DatabaseHelper dbHelper;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_add_notification);

        btnAddNotification = findViewById(R.id.btnAddNotification);
        btnDeleteNotification = findViewById(R.id.btnDeleteNotification);
        NotificationName = findViewById(R.id.NotificationName);
        NotificationDescription = findViewById(R.id.NotificationDescription);
        NotificationIdToDelete = findViewById(R.id.NotificationIdToDelete);
        btnshowNotify = findViewById(R.id.btnshowNotify);

        dbHelper = new DatabaseHelper(this);

        btnAddNotification.setOnClickListener(v -> addNotiInAdmin());
        btnDeleteNotification.setOnClickListener(view -> deleteNotiInAdmin());

        btnshowNotify.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent i = new Intent(addNotification.this, ShowAllNotificationForAdmin.class);
                startActivity(i);
            }
        });


    }

    private void deleteNotiInAdmin() {
        String NotiIdstr = NotificationIdToDelete.getText().toString().trim();

        if (NotiIdstr.isEmpty()) {
            Toast.makeText(this, "Please enter Notification ID", Toast.LENGTH_SHORT).show();
            return;
        }

        int notificatioId = Integer.parseInt(NotiIdstr);
        boolean success = dbHelper.deleteNotification(notificatioId);

        if (success) {
            Toast.makeText(this, "Notification deleted successfully!", Toast.LENGTH_SHORT).show();
            NotificationIdToDelete.setText("");
        } else {
            Toast.makeText(this, "Notification not found", Toast.LENGTH_SHORT).show();
        }
    }

    private void addNotiInAdmin() {
        String name = NotificationName.getText().toString().trim();
        String description = NotificationDescription.getText().toString().trim();

        if (name.isEmpty() || description.isEmpty() ) {
            Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show();
            return;
        }


        boolean success = dbHelper.addNotification(name, description);

        if (success) {
            Toast.makeText(this, "Notification added successfully!", Toast.LENGTH_SHORT).show();
            NotificationName.setText("");
            NotificationDescription.setText("");
        } else {
            Toast.makeText(this, "Error adding Notification", Toast.LENGTH_SHORT).show();
        }
    }
    }