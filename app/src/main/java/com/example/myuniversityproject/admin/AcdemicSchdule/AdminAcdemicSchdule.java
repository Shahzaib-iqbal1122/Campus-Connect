package com.example.myuniversityproject.admin.AcdemicSchdule;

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
import com.example.myuniversityproject.admin.AcdemicSchdule.showallAcademic.showAllAcademic;
import com.example.myuniversityproject.database.DatabaseHelper;

public class AdminAcdemicSchdule extends AppCompatActivity {

    private EditText etUserId, etCourseCode, etDay, etTime;
    private Button btnUpdateSchedule, btnDeleteSchedule,btnshowAllacademic;
    private DatabaseHelper dbHelper;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_admin_acdemic_schdule);

        etUserId = findViewById(R.id.etUserId);
        etCourseCode = findViewById(R.id.etCourseCode);
        etDay = findViewById(R.id.etDay);
        etTime = findViewById(R.id.etTime);
        btnUpdateSchedule = findViewById(R.id.btnUpdateSchedule);
        btnDeleteSchedule = findViewById(R.id.btnDeleteSchedule);
        btnshowAllacademic = findViewById(R.id.btnshowAllacademic);

        dbHelper = new DatabaseHelper(this);

        btnshowAllacademic.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent i = new Intent(AdminAcdemicSchdule.this, showAllAcademic.class);
                startActivity(i);
            }
        });

        btnUpdateSchedule.setOnClickListener(v -> updateSchedule());
        btnDeleteSchedule.setOnClickListener(v -> deleteSchedule());
    }

    private void updateSchedule() {
        String userIdStr = etUserId.getText().toString().trim();
        String courseCode = etCourseCode.getText().toString().trim();
        String day = etDay.getText().toString().trim();
        String time = etTime.getText().toString().trim();
        if (userIdStr.isEmpty() || courseCode.isEmpty() || day.isEmpty() || time.isEmpty()) {
            Toast.makeText(this, "All fields are required!", Toast.LENGTH_SHORT).show();
            return;
        }
        int userId = Integer.parseInt(userIdStr);
        dbHelper.addOrUpdateSchedule(userId, courseCode, day, time);
        Toast.makeText(this, "Schedule Updated Successfully!", Toast.LENGTH_SHORT).show();
    }


    private void deleteSchedule() {
        String userIdStr = etUserId.getText().toString().trim();
        if (userIdStr.isEmpty()) {
            Toast.makeText(this, "Enter User ID to delete schedule!", Toast.LENGTH_SHORT).show();
            return;
        }
        int userId = Integer.parseInt(userIdStr);
        boolean isDeleted = dbHelper.deleteSchedule(userId);
        if (isDeleted) {
            Toast.makeText(this, "Schedule Deleted Successfully!", Toast.LENGTH_SHORT).show();
        } else {
            Toast.makeText(this, "No Schedule Found!", Toast.LENGTH_SHORT).show();
        }
    }




}