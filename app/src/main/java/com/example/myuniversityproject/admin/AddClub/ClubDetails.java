package com.example.myuniversityproject.admin.AddClub;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.provider.MediaStore;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

import com.example.myuniversityproject.R;
import com.example.myuniversityproject.admin.AddClub.ShowAllClub.Admin_Show_All_Club;
import com.example.myuniversityproject.admin.AddClub.UserJoinedClub.UserjoinedClubAdmin;
import com.example.myuniversityproject.database.DatabaseHelper;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;

public class ClubDetails extends AppCompatActivity {

    private static final int PICK_IMAGE_REQUEST = 1;
    private ImageView clubImage;
    private EditText clubName, clubDescription, clubIdToDelete;

    private Button showAllClub , StudentJoinedClub;
    private Uri imageUri;
    private String imagePath;
    private DatabaseHelper dbHelper; // SQLite Database Helper

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_club_details);

        // Initialize UI elements
        clubImage = findViewById(R.id.clubImage);
        clubName = findViewById(R.id.clubName);
        clubDescription = findViewById(R.id.clubDescription);
        clubIdToDelete = findViewById(R.id.clubIdToDelete);
        Button btnSelectClubImage = findViewById(R.id.btnSelectClubImage);
        Button btnAddClub = findViewById(R.id.btnAddClub);
        Button btnDeleteClub = findViewById(R.id.btnDeleteClub);
        showAllClub = findViewById(R.id.btnshowClub);
        StudentJoinedClub = findViewById(R.id.StudentJoinedClub);


        showAllClub.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent i = new Intent(ClubDetails.this, Admin_Show_All_Club.class);
                startActivity(i);
            }
        });

        StudentJoinedClub.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent i = new Intent(ClubDetails.this, UserjoinedClubAdmin.class);
                startActivity(i);
            }
        });


        dbHelper = new DatabaseHelper(this);

        // Select Image Button Click
        btnSelectClubImage.setOnClickListener(v -> openGallery());

        // Add Club Button Click
        btnAddClub.setOnClickListener(v -> addClub());

        // Delete Club Button Click
        btnDeleteClub.setOnClickListener(v -> deleteClub());
    }


    // Open Gallery to Select Image
    private void openGallery() {
        Intent intent = new Intent(Intent.ACTION_PICK, MediaStore.Images.Media.EXTERNAL_CONTENT_URI);
        startActivityForResult(intent, PICK_IMAGE_REQUEST);
    }

    // Handle Selected Image
    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == PICK_IMAGE_REQUEST && resultCode == RESULT_OK && data != null) {
            imageUri = data.getData();
            clubImage.setImageURI(imageUri);
            imagePath = saveImageToLocalStorage(imageUri); // ✅ Save image to local storage
        }
    }

    // ✅ Save Image to Local Storage
    private String saveImageToLocalStorage(Uri uri) {
        File directory = new File(getFilesDir(), "app_images");
        if (!directory.exists()) {
            directory.mkdirs();
        }

        String fileName = System.currentTimeMillis() + ".jpg";
        File file = new File(directory, fileName);

        try (InputStream in = getContentResolver().openInputStream(uri);
             FileOutputStream out = new FileOutputStream(file)) {

            byte[] buffer = new byte[1024];
            int length;
            while ((length = in.read(buffer)) > 0) {
                out.write(buffer, 0, length);
            }
        } catch (IOException e) {
            e.printStackTrace();
            return null;
        }

        return file.getAbsolutePath();
    }

    // ✅ Add Club to Database
    private void addClub() {
        String name = clubName.getText().toString().trim();
        String description = clubDescription.getText().toString().trim();

        if (name.isEmpty() || description.isEmpty() || imagePath == null) {
            Toast.makeText(this, "Please enter all details", Toast.LENGTH_SHORT).show();
            return;
        }

        long result = dbHelper.insertClubActivity(name, description, imagePath); // ✅ Save image path
        if (result != -1) {
            Toast.makeText(this, "Club Added Successfully!", Toast.LENGTH_SHORT).show();
            clubName.setText("");
            clubDescription.setText("");
            clubImage.setImageResource(android.R.color.darker_gray);
        } else {
            Toast.makeText(this, "Failed to Add Club", Toast.LENGTH_SHORT).show();
        }
    }

    // ✅ Delete Club from Database
    private void deleteClub() {
        String clubId = clubIdToDelete.getText().toString().trim();
        if (clubId.isEmpty()) {
            Toast.makeText(this, "Enter Club ID", Toast.LENGTH_SHORT).show();
            return;
        }

        dbHelper.deleteClubActivity(Integer.parseInt(clubId));
        Toast.makeText(this, "Club Deleted Successfully!", Toast.LENGTH_SHORT).show();
    }
}