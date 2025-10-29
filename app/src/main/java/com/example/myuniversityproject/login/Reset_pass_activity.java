package com.example.myuniversityproject.login;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

import com.example.myuniversityproject.R;
import com.example.myuniversityproject.database.DatabaseHelper;

import org.mindrot.jbcrypt.BCrypt;

public class Reset_pass_activity extends AppCompatActivity {

    EditText pass1;
    EditText pass2;
    Button  reset_btn;
    Button loginBtn;

    //Declare TextWatcher as a class-level Field
    private final TextWatcher passwordWatcher = new TextWatcher() {
        @Override
        public void beforeTextChanged(CharSequence s, int start, int count, int after) {}

        @Override
        public void onTextChanged(CharSequence s, int start, int before, int count) {
            String password1 = pass1.getText().toString().trim();
            String password2 = pass2.getText().toString().trim();

            //unable Reset button only if both fields are nonempty and passwords match
        }

        @Override
        public void afterTextChanged(Editable s) {}
    };


    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_reset_pass);

      pass1 = findViewById(R.id.pass1_edit_text);
      pass2 = findViewById(R.id.pass2_edit_text);
      reset_btn = findViewById(R.id.pass_reset_btn);
      loginBtn = findViewById(R.id.login_Btn);

      //Initially, set the login button visibility to Gone
        loginBtn.setVisibility(View.GONE);

        //Add TextWatcher to monitor input in both password fields
//        pass1.addTextChangedListener(passwordWatcher);
//        pass2.addTextChangedListener(passwordWatcher);

        String userEmail = getIntent().getStringExtra("user_email");

        //Initialize Database
        DatabaseHelper dbHelper = new DatabaseHelper(this);


        //Set onClickListener for reset Button
        reset_btn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String password1 = pass1.getText().toString().trim();
                String password2 = pass2.getText().toString().trim();

                if (password1.isEmpty()){
                    pass1.setError("password is required");
                    pass1.requestFocus();
                    return;
                }

                if (password1.length()< 6 ){
                    pass1.setError("Password must be at least 6 characters long");
                    pass1.requestFocus();
                    return;
                }

                if (!password1.matches(".*[A-Z].*") ){
                    pass1.setError("Password must contain at least one uppercass letter");
                    pass1.requestFocus();
                    return;
                }

                if (!password1.matches(".*[a-z].*")){
                    pass1.setError("password must contail at least one lowercase letter");
                    pass1.requestFocus();
                    return;
                }

                if (password2.isEmpty()){
                    pass2.setError("password is required");
                    pass2.requestFocus();
                    return;
                }

                if (password2.length()< 6 ){
                    pass2.setError("Password must be at least 6 characters long");
                    pass2.requestFocus();
                    return;
                }

                if (!password2.matches(".*[A-Z].*") ){
                    pass2.setError("Password must contain at least one Uppercase letter");
                    pass2.requestFocus();
                    return;
                }

                if (!password2.matches(".*[a-z].*")){
                    pass2.setError("password must contain at least one lowercase letter");
                    pass2.requestFocus();
                    return;
                }

                if (!password1.equals(password2)) {
                    Toast.makeText(Reset_pass_activity.this, "Passwords do not match!", Toast.LENGTH_SHORT).show();
                    return;
                }

                // Hash the new password using BCrypt
                String hashedPassword = BCrypt.hashpw(password1, BCrypt.gensalt());

                // Update the password in the database
                boolean isUpdated = dbHelper.updatePassword(userEmail, hashedPassword);
                if (isUpdated) {
                    Toast.makeText(Reset_pass_activity.this, "Password reset successful!", Toast.LENGTH_SHORT).show();
                    loginBtn.setVisibility(View.VISIBLE);
                } else {
                    Toast.makeText(Reset_pass_activity.this, "Error updating password", Toast.LENGTH_SHORT).show();
                }
            }
        });

                loginBtn.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        Intent i = new Intent(Reset_pass_activity.this, Login_Activity.class);
                        startActivity(i);
                    }
                });

    }
}

















