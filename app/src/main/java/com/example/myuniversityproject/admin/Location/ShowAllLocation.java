package com.example.myuniversityproject.admin.Location;

import android.annotation.SuppressLint;
import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.SearchView;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.myuniversityproject.R;
import com.example.myuniversityproject.admin.AcdemicSchdule.showallAcademic.AcademicAdapter;
import com.example.myuniversityproject.admin.AcdemicSchdule.showallAcademic.AcademicModelClass;
import com.example.myuniversityproject.admin.addNotification.ShowAllNotification.AllNotificationAdapter;
import com.example.myuniversityproject.admin.addNotification.ShowAllNotification.ShowAllNotificationModelClass;
import com.example.myuniversityproject.database.DatabaseHelper;

import java.util.ArrayList;
import java.util.List;

public class ShowAllLocation extends AppCompatActivity {

    private RecyclerView recyclerView2;
    private DatabaseHelper dbHelper;
    private LocationAdapter adapter;
    private List<LocationModelClass> locationList;

    private SearchView searchViewUserId;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_show_all_location);



        recyclerView2 = findViewById(R.id.recyclerView2);
        searchViewUserId = findViewById(R.id.searchViewUserId);
        recyclerView2.setLayoutManager(new LinearLayoutManager(this));

        dbHelper = new DatabaseHelper(this);
        locationList = dbHelper.getAllLocationForAdmin();

        adapter = new LocationAdapter(this,locationList);
        recyclerView2.setAdapter(adapter);

        searchViewUserId.requestFocus();
        searchViewUserId.setOnClickListener(v -> searchViewUserId.setIconified(false));

        searchViewUserId.setOnQueryTextListener(new SearchView.OnQueryTextListener() {
            @Override
            public boolean onQueryTextSubmit(String query) {
                filterById(query);
                return true;
            }
            @Override
            public boolean onQueryTextChange(String newText) {
                filterById(newText);
                return true;
            }
            private void filterById(String text) {
                List<LocationModelClass> filteredList = new ArrayList<>();
                for (LocationModelClass item : locationList) {
                    if (String.valueOf(item.getId()).contains(text.trim())) {
                        filteredList.add(item);
                    }
                }
                adapter.filterList(filteredList);
            }
        });

    }
}