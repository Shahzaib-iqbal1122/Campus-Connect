package com.example.myuniversityproject.admin.AllProfessor;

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
import com.example.myuniversityproject.admin.AllProfessor.ListOfProfessor.AdminListOfProfessor;
import com.example.myuniversityproject.database.DatabaseHelper;

public class AdminShowAllProfessor extends AppCompatActivity {

    EditText editProfessorName, editDepartment,editSamester;
    Button buttonAddProfessor,buttonListOfProfessor;
    DatabaseHelper dbHelper;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_admin_show_all_professor);

        editProfessorName = findViewById(R.id.editProfessorName);
        editDepartment = findViewById(R.id.editDepartment);
        editSamester = findViewById(R.id.editSamester);
        buttonAddProfessor = findViewById(R.id.buttonAddProfessor);
        buttonListOfProfessor = findViewById(R.id.buttonListOfProfessor);
        EditText editProfessorIdToDelete = findViewById(R.id.editProfessorIdToDelete);
        Button buttonDeleteById = findViewById(R.id.buttonDeleteProfessorById);


        dbHelper = new DatabaseHelper(this);

        buttonListOfProfessor.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent i = new Intent(AdminShowAllProfessor.this, AdminListOfProfessor.class);
                startActivity(i);
            }
        });

        buttonAddProfessor.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String name = editProfessorName.getText().toString().trim();
                String dept = editDepartment.getText().toString().trim();
                String sem = editSamester.getText().toString().trim();

                if (!name.isEmpty() && !dept.isEmpty() && !sem.isEmpty()) {
                    boolean result = dbHelper.insertProfessor(name, dept, Integer.parseInt(sem));

                    if (result) {
                        Toast.makeText(AdminShowAllProfessor.this, "Professor Added", Toast.LENGTH_SHORT).show();
                        editProfessorName.setText("");
                        editDepartment.setText("");
                    } else {
                        Toast.makeText(AdminShowAllProfessor.this, "Failed to Add", Toast.LENGTH_SHORT).show();
                    }
                } else {
                    Toast.makeText(AdminShowAllProfessor.this, "Fill all fields", Toast.LENGTH_SHORT).show();
                }
            }
        });

        buttonDeleteById.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String idText = editProfessorIdToDelete.getText().toString().trim();
                if (!idText.isEmpty()) {
                    int id = Integer.parseInt(idText);
                    boolean deleted = dbHelper.deleteProfessorById(id);
                    if (deleted) {
                        Toast.makeText(AdminShowAllProfessor.this, "Professor Deleted by ID", Toast.LENGTH_SHORT).show();
                        editProfessorIdToDelete.setText("");
                    } else {
                        Toast.makeText(AdminShowAllProfessor.this, "ID not found", Toast.LENGTH_SHORT).show();
                    }
                } else {
                    Toast.makeText(AdminShowAllProfessor.this, "Enter ID to delete", Toast.LENGTH_SHORT).show();
                }
            }
        });


    }
}