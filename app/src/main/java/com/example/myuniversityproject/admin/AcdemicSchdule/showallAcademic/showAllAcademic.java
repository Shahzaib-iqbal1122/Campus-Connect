package com.example.myuniversityproject.admin.AcdemicSchdule.showallAcademic;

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
import com.example.myuniversityproject.admin.SamesterAndDegree.AllDandSforAdmin.DandSAdapter;
import com.example.myuniversityproject.admin.SamesterAndDegree.AllDandSforAdmin.DandSModelClass;
import com.example.myuniversityproject.database.DatabaseHelper;

import java.util.ArrayList;
import java.util.List;

public class showAllAcademic extends AppCompatActivity {

    private RecyclerView recyclerView3;
    private DatabaseHelper dbHelper;
    private AcademicAdapter adapter;

    private List<AcademicModelClass> AcademicList; // ✅ Global list
    private SearchView searchViewUserId;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_show_all_academic);

        recyclerView3 = findViewById(R.id.recyclerView3);
        searchViewUserId = findViewById(R.id.searchViewUserId);
        recyclerView3.setLayoutManager(new LinearLayoutManager(this));

        dbHelper = new DatabaseHelper(this);
        AcademicList = dbHelper.getAllAcademicForAdmin();
        adapter = new AcademicAdapter(this,AcademicList);
        recyclerView3.setAdapter(adapter);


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
                List<AcademicModelClass> filteredList = new ArrayList<>();
                for (AcademicModelClass item : AcademicList) {
                    if (String.valueOf(item.getUserId()).contains(text.trim())) {
                        filteredList.add(item);
                    }
                }
                adapter.filterList(filteredList);
            }
        });

    }
}