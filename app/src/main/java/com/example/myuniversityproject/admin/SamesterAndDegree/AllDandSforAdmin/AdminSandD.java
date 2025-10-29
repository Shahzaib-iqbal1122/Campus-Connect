package com.example.myuniversityproject.admin.SamesterAndDegree.AllDandSforAdmin;

import android.os.Bundle;
import androidx.appcompat.widget.SearchView;
import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.example.myuniversityproject.R;
import com.example.myuniversityproject.database.DatabaseHelper;
import java.util.ArrayList;
import java.util.List;

public class AdminSandD extends AppCompatActivity {

    private RecyclerView recyclerView3;
    private DatabaseHelper dbHelper;
    private DandSAdapter adapter;

    private List<DandSModelClass> DandSList; // ✅ Global list
    private SearchView searchViewUserId;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_admin_sand_d);

        recyclerView3 = findViewById(R.id.recyclerView3);
        searchViewUserId = findViewById(R.id.searchViewUserId);
        recyclerView3.setLayoutManager(new LinearLayoutManager(this));

        dbHelper = new DatabaseHelper(this);
        DandSList = dbHelper.getAllDandSForAdmin();
        adapter = new DandSAdapter(this, DandSList);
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
                List<DandSModelClass> filteredList = new ArrayList<>();
                for (DandSModelClass item : DandSList) {
                    if (String.valueOf(item.getId()).contains(text.trim())) {
                        filteredList.add(item);
                    }
                }
                adapter.filterList(filteredList);
            }
        });




    }
}