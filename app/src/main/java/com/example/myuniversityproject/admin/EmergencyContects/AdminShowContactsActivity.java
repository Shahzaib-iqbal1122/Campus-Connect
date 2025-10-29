package com.example.myuniversityproject.admin.EmergencyContects;

import android.annotation.SuppressLint;
import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.SearchView;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.myuniversityproject.R;
import com.example.myuniversityproject.admin.AcdemicSchdule.showallAcademic.AcademicModelClass;
import com.example.myuniversityproject.database.DatabaseHelper;

import java.util.ArrayList;
import java.util.List;

public class AdminShowContactsActivity extends AppCompatActivity {

    private RecyclerView recyclerViewContacts;
    private ContactAdapter contactAdapter;
    private DatabaseHelper databaseHelper;

    private List<EmergencyContactModel> contactList; // ✅ Global list
    private SearchView searchViewUserId;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_admin_show_contacts);

        recyclerViewContacts = findViewById(R.id.recyclerViewContacts);
        searchViewUserId = findViewById(R.id.searchViewUserId);
        recyclerViewContacts.setLayoutManager(new LinearLayoutManager(this));

        databaseHelper = new DatabaseHelper(this);
        contactList = databaseHelper.getAllContactsForAdmin();
        contactAdapter = new ContactAdapter(contactList);
        recyclerViewContacts.setAdapter(contactAdapter);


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
                    List<EmergencyContactModel> filteredList = new ArrayList<>();
                    for (EmergencyContactModel item : contactList) {
                        if (String.valueOf(item.getId()).contains(text.trim())) {
                            filteredList.add(item);
                        }
                    }
                    contactAdapter.filterList(filteredList);
                }
        });


    }
}