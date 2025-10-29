package com.example.myuniversityproject.admin.addEvent;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.provider.MediaStore;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.myuniversityproject.R;
import com.example.myuniversityproject.admin.addEvent.showallEvent.AllEventforAdmin;
import com.example.myuniversityproject.database.DatabaseHelper;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;

import de.hdodenhof.circleimageview.CircleImageView;

public class EventDetails extends AppCompatActivity {

    private static final int PICK_IMAGE_REQUEST = 1;
    private CircleImageView eventImage;
    private Button btnSelectImage , btnAddEvent, btnDeleteEvent, btnshowallevent;
    private EditText eventName, eventDescription, eventIdToDelete;
    private Uri imageUri;

    private Bitmap selectedBitmap;
    private DatabaseHelper databaseHelper;



    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_event_details);

        eventImage = findViewById(R.id.eventImage);
        btnSelectImage = findViewById(R.id.btnSelectImage);
        eventName = findViewById(R.id.eventName);
        eventDescription = findViewById(R.id.eventDescription);
        btnAddEvent = findViewById(R.id.btnAddEvent);
        eventIdToDelete = findViewById(R.id.eventIdToDelete);
        btnDeleteEvent = findViewById(R.id.btnDeleteEvent);
        btnshowallevent = findViewById(R.id.btnshowallevent);

        databaseHelper = new DatabaseHelper(this);

        btnSelectImage.setOnClickListener(v -> selectImage());
        btnAddEvent.setOnClickListener(v -> addEvent());
        btnDeleteEvent.setOnClickListener(v -> deleteEvent());

        btnshowallevent.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent i = new Intent(EventDetails.this, AllEventforAdmin.class);
                startActivity(i);
            }
        });




    }

    // All functions

    private void selectImage(){
        Intent intent = new Intent(Intent.ACTION_PICK, MediaStore.Images.Media.EXTERNAL_CONTENT_URI);
        intent.setType("image/*");
        startActivityForResult(intent, PICK_IMAGE_REQUEST);
    }

    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);

        if (requestCode == PICK_IMAGE_REQUEST && resultCode == RESULT_OK && data != null && data.getData() != null) {
            imageUri = data.getData(); // Get Image URI

            try {
                // Save the selected image to internal storage
                String filePath = saveImageToInternalStorage(imageUri);

                if (filePath != null) {
                    selectedBitmap = MediaStore.Images.Media.getBitmap(getContentResolver(), imageUri);
                    eventImage.setImageBitmap(selectedBitmap); // Set Image in CircleImageView
                    imageUri = Uri.fromFile(new File(filePath)); // Update imageUri to saved file path
                } else {
                    Toast.makeText(this, "Failed to save image", Toast.LENGTH_SHORT).show();
                }

            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }


    private void addEvent() {
        String name = eventName.getText().toString().trim();
        String description = eventDescription.getText().toString().trim();

        if (name.isEmpty() || description.isEmpty() || imageUri == null) {
            Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show();
            return;
        }

        String imagePath = imageUri.getPath();

        boolean success = databaseHelper.addEvent(name, description, imagePath);

        if (success) {
            Toast.makeText(this, "Event added successfully!", Toast.LENGTH_SHORT).show();
            eventName.setText("");
            eventDescription.setText("");
            eventImage.setImageResource(R.drawable.circle_image);
        } else {
            Toast.makeText(this, "Error adding event", Toast.LENGTH_SHORT).show();
        }
    }



    private void deleteEvent() {
        String eventIdStr = eventIdToDelete.getText().toString().trim();

        if (eventIdStr.isEmpty()) {
            Toast.makeText(this, "Please enter Event ID", Toast.LENGTH_SHORT).show();
            return;
        }

        int eventId = Integer.parseInt(eventIdStr);
        boolean success = databaseHelper.deleteEvent(eventId);

        if (success) {
            Toast.makeText(this, "Event deleted successfully!", Toast.LENGTH_SHORT).show();
            eventIdToDelete.setText("");
        } else {
            Toast.makeText(this, "Event not found", Toast.LENGTH_SHORT).show();
        }
    }


    private String saveImageToInternalStorage(Uri imageUri) {
        try {
            Bitmap bitmap = MediaStore.Images.Media.getBitmap(getContentResolver(), imageUri);
            File directory = getDir("images", Context.MODE_PRIVATE);
            File file = new File(directory, System.currentTimeMillis() + ".jpg");

            FileOutputStream fos = new FileOutputStream(file);
            bitmap.compress(Bitmap.CompressFormat.JPEG, 100, fos);
            fos.close();

            return file.getAbsolutePath(); // Return the saved image path
        } catch (IOException e) {
            e.printStackTrace();
            return null;
        }
    }










}