package com.example.myuniversityproject.bottomBarButtom.Discussion;

import android.database.Cursor;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.myuniversityproject.R;
import com.example.myuniversityproject.database.DatabaseHelper;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;

public class Discussion extends AppCompatActivity {

    private RecyclerView recyclerView;
    private DiscussionAdapter adapter;
    private List<DiscussionModel> discussionList;
    private DatabaseHelper databaseHelper;
    private EditText edtDiscussion;
    private Button btnPostDiscussion;
    private int userId; ; // Placeholder for current user

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_discussion);

       userId = getIntent().getIntExtra("userId", -1);

        databaseHelper = new DatabaseHelper(this);
        recyclerView = findViewById(R.id.recyclerDiscussion);
        edtDiscussion = findViewById(R.id.edtDiscussion);
        btnPostDiscussion = findViewById(R.id.btnPostDiscussion);

        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        discussionList = new ArrayList<>();
        adapter = new DiscussionAdapter(discussionList);
        recyclerView.setAdapter(adapter);

        loadDiscussions();

        btnPostDiscussion.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String discussionText = edtDiscussion.getText().toString().trim();
                if (!discussionText.isEmpty()) {
                    if (userId != -1) {  // Ensure user ID is valid
                        databaseHelper.insertDiscussion(userId, discussionText);
                        edtDiscussion.setText("");
                        loadDiscussions();

                        recyclerView.post(new Runnable() {
                            @Override
                            public void run() {
                                recyclerView.smoothScrollToPosition(discussionList.size() - 1);
                            }
                        });
                    } else {
                        Toast.makeText(Discussion.this, "User not logged in!", Toast.LENGTH_SHORT).show();
                    }
                }
            }
        });
    }

    private String formatTimestamp(long millis) {
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd hh:mm a", Locale.getDefault());
        return sdf.format(new Date(millis));
    }

    private void loadDiscussions() {
        discussionList.clear();
        Cursor cursor = databaseHelper.getAllDiscussions();
        if (cursor.moveToFirst()) {
            do {
                int id = cursor.getInt(0);
                int userId = cursor.getInt(1);
                String text = cursor.getString(2);
                long timestampMillis = cursor.getLong(3); // ✅ Fetch raw timestamp as long

                String formattedTime = formatTimestamp(timestampMillis); // ✅ Format timestamp

                discussionList.add(new DiscussionModel(id, userId, text, formattedTime)); // ✅ Use formatted time
            } while (cursor.moveToNext());
        }
        cursor.close();
        adapter.notifyDataSetChanged();

        // Scroll to last item after dataset changes
        recyclerView.post(new Runnable() {
            @Override
            public void run() {
                if (discussionList.size() > 0) {
                    recyclerView.smoothScrollToPosition(discussionList.size() - 1);
                }
            }
        });
    }
}