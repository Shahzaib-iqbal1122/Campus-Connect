package com.example.myuniversityproject.login;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

import com.example.myuniversityproject.R;
import com.example.myuniversityproject.database.DatabaseHelper;

public class Forget_pass_activity extends AppCompatActivity {

    EditText emailText;
    TextView accountText;
    Button resetBtn;

    DatabaseHelper dbhelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_forget_pass);


        resetBtn = findViewById(R.id.pass_reset_btn);
        emailText = findViewById(R.id.email_edit_text);

        //Initialize Database Helper
        dbhelper = new DatabaseHelper(this);


        resetBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String inputEmail = emailText.getText().toString().trim();
                Log.d("DEBUG", "Input Email: " + inputEmail);

                if(inputEmail.isEmpty()){
                    emailText.setError("Email is required");
                    emailText.requestFocus();
                    return;
                }

                if (!android.util.Patterns.EMAIL_ADDRESS.matcher(inputEmail).matches()){
                    emailText.setError("Enter a valid email address");
                    emailText.requestFocus();
                    return;
                }
                //Check if email exist in database
                boolean emailExists = dbhelper.checkEmailExist(inputEmail);
                if (emailExists){
                    Intent i = new Intent(Forget_pass_activity.this, Reset_pass_activity.class);
                    i.putExtra("user_email", inputEmail);
                    startActivity(i);
                }else {
                    // Email not found, show toast message
                    Toast.makeText(Forget_pass_activity.this, "Email not found in our records.", Toast.LENGTH_SHORT).show();
                }
            }
        });

    }
}