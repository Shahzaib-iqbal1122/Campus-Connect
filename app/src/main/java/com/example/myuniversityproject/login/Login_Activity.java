package com.example.myuniversityproject.login;
import android.annotation.SuppressLint;
import android.content.Intent;


import android.os.Bundle;
import android.text.InputType;
import android.util.Log;
import android.util.Patterns;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import com.example.myuniversityproject.R;
import com.example.myuniversityproject.admin.AdminDashboardActivity;
import com.example.myuniversityproject.dashboard.Dashboard;
import com.example.myuniversityproject.dashboard.TopBar;
import com.example.myuniversityproject.database.DatabaseHelper;
import org.mindrot.jbcrypt.BCrypt;

import java.util.List;


public class Login_Activity extends AppCompatActivity {
    EditText email, password;
    TextView forgetpass, accountBtn, googleBtn, userRole;
    ImageView eyeView;
    Button loginBtn;
    TopBar topBar;
    private int userId;
    private String userName;

    //database Instance
    DatabaseHelper dbhelper;


    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);



        // Initialize views
        loginBtn = findViewById(R.id.login_btn);
        email = findViewById(R.id.email_edit_text);
        password = findViewById(R.id.pass_edit_text);
        forgetpass = findViewById(R.id.forget_pass_text);
        userRole = findViewById(R.id.userRole);
        eyeView = findViewById(R.id.eye_view);


       dbhelper = new DatabaseHelper(this);

        // "Forget Password" button functionality
        forgetpass.setOnClickListener(v -> {
            Intent i = new Intent(Login_Activity.this, Forget_pass_activity.class);
            startActivity(i);
        });


        // Login button functionality
        loginBtn.setOnClickListener(v -> {
            String inputEmail = email.getText().toString().trim();
            String inputPass = password.getText().toString().trim();


            Log.d("DEBUG", "Input Email: " + inputEmail); // Log email input
            Log.d("DEBUG", "Input Password: " + inputPass); // Log password input


            if (inputEmail.isEmpty()) {
                email.setError("Email is required");
                email.requestFocus();
                return;
            }
            if (!Patterns.EMAIL_ADDRESS.matcher(inputEmail).matches()) {
                email.setError("Enter a valid email");
                email.requestFocus();
                return;
            }

            if (inputPass.isEmpty()) {
                password.setError("Password is required");
                password.requestFocus();
                return;
            }


            String storedHashedPassword;

            if (inputEmail.endsWith("@campusconnect.com")) {
                // Admin login: get password from admin table
                storedHashedPassword = dbhelper.getAdminPasswordByEmail(inputEmail);
            } else {
                // Student login: get password from users table
                storedHashedPassword = dbhelper.getPasswordByEmail(inputEmail);
            }

// Check if we got the password
            if (storedHashedPassword != null) { // 👈 null check first
                boolean isPasswordCorrect = BCrypt.checkpw(inputPass, storedHashedPassword);

                if (isPasswordCorrect) {  // 👈 password is correct
                    if (inputEmail.endsWith("@campusconnect.com")) {
                        // Admin dashboard
                        boolean isAdmin = dbhelper.isAdmin(inputEmail, inputPass);
                        if (isAdmin) {
                            Intent intent = new Intent(Login_Activity.this, AdminDashboardActivity.class);
                            startActivity(intent);
                            finish();
                        } else {
                            Toast.makeText(Login_Activity.this, "Invalid Admin Credentials", Toast.LENGTH_SHORT).show();
                        }
                    } else {
                        // Student dashboard
                        int userId = dbhelper.getUserIdByEmail(inputEmail);
                        Intent dashboardIntent = new Intent(Login_Activity.this, Dashboard.class);
                        dashboardIntent.putExtra("userId", userId);
                        dashboardIntent.putExtra("userName", extractUsernameFromEmail(inputEmail));
                        startActivity(dashboardIntent);
                        finish();
                    }
                } else {
                    Log.d("DEBUG", "Password is incorrect.");
                    Toast.makeText(Login_Activity.this, "Invalid password", Toast.LENGTH_SHORT).show();
                }
            } else {
                Toast.makeText(Login_Activity.this, "Email not registered", Toast.LENGTH_SHORT).show();
            }

        });

        // Toggle password visibility
        eyeView.setOnClickListener(new View.OnClickListener() {
            boolean isPasswordVisible = false;

            @Override
            public void onClick(View v) {
                if (isPasswordVisible) {
                    password.setInputType(InputType.TYPE_CLASS_TEXT | InputType.TYPE_TEXT_VARIATION_PASSWORD);
                    eyeView.setImageResource(R.drawable.ic_eye_closed);
                } else {
                    password.setInputType(InputType.TYPE_CLASS_TEXT | InputType.TYPE_TEXT_VARIATION_VISIBLE_PASSWORD);
                    eyeView.setImageResource(R.drawable.ic_eye_open);
                }
                password.setSelection(password.getText().length());
                isPasswordVisible = !isPasswordVisible;
            }
        });
    }

    private String extractUsernameFromEmail(String inputEmail) {
        if (inputEmail != null && inputEmail.contains("@")) {
            int index = inputEmail.indexOf('@');
            String username = inputEmail.substring(0, index).trim();

            // Replace dots and underscores with spaces for better readability
            username = username.replace(".", " ").replace("_", " ");
            return username;
        }
        return inputEmail; // Return full email if no '@' found
    }
    }
