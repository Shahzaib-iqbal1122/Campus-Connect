package com.example.myuniversityproject.admin.Admin;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

import com.example.myuniversityproject.R;
import com.example.myuniversityproject.admin.Admin.showallAdmin.ShowAllAdmin;
import com.example.myuniversityproject.database.DatabaseHelper;

import org.mindrot.jbcrypt.BCrypt;

public class AddAdminActivity extends AppCompatActivity {

    EditText nameEditText, emailEditText, passwordEditText, admin_Delete_edittext;
    Button saveAdminBtn, AdminDeletebtn,showallAdmin;
    DatabaseHelper dbHelper;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_add_admin);

        emailEditText = findViewById(R.id.admin_email_edittext);
        passwordEditText = findViewById(R.id.admin_password_edittext);
        saveAdminBtn = findViewById(R.id.save_admin_button);
        admin_Delete_edittext = findViewById(R.id.admin_Delete_edittext);
        AdminDeletebtn = findViewById(R.id.AdminDeletebtn);
        showallAdmin = findViewById(R.id.showallAdmin);

        dbHelper = new DatabaseHelper(this);

        showallAdmin.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent i = new Intent(AddAdminActivity.this, ShowAllAdmin.class);
                startActivity(i);
            }
        });

        AdminDeletebtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                DeleteAdmin();
            }
        });

        saveAdminBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                saveAdmin();
            }
        });
    }

    private void DeleteAdmin() {
        String Id = admin_Delete_edittext.getText().toString().trim();
        if(TextUtils.isEmpty(Id)){
            Toast.makeText(this, "Please Enter Id", Toast.LENGTH_SHORT).show();
        }

        boolean isDeleted = dbHelper.deleteAdmin(Integer.parseInt(Id));
        if (isDeleted) {
            Toast.makeText(this, "Admin Id Deleted", Toast.LENGTH_SHORT).show();
            finish(); // back to Admin Dashboard
        } else {
            Toast.makeText(this, "Failed to Delete Admin Id", Toast.LENGTH_SHORT).show();
        }
    }

    private void saveAdmin() {
        String email = emailEditText.getText().toString().trim();
        String password = passwordEditText.getText().toString().trim();

        if ( TextUtils.isEmpty(email) || TextUtils.isEmpty(password)) {
            Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show();
            return;
        }

        String hashedPassword = BCrypt.hashpw(password, BCrypt.gensalt(10));

        boolean isInserted = dbHelper.addAdminforAdmin(email, hashedPassword);

        if (isInserted) {
            Toast.makeText(this, "Admin added successfully", Toast.LENGTH_SHORT).show();
            finish(); // back to Admin Dashboard
        } else {
            Toast.makeText(this, "Failed to add admin", Toast.LENGTH_SHORT).show();
        }


    }
}