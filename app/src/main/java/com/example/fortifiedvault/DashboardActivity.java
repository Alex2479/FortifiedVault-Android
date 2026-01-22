package com.example.fortifiedvault;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.io.File;
import java.util.ArrayList;
import java.util.List;

public class DashboardActivity extends AppCompatActivity {

    private RecyclerView recyclerView;
    private SecretAdapter adapter;
    private List<String> secretFiles;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_dashboard);

        // 1. Setup Add Button
        Button btnAdd = findViewById(R.id.btnAdd);
        btnAdd.setOnClickListener(view -> {
            Intent intent = new Intent(DashboardActivity.this, EditorActivity.class);
            startActivity(intent);
        });

        // 2. Setup Logout Button (NEW)
        Button btnLogout = findViewById(R.id.btnLogout); // Make sure you added this ID in XML!
        btnLogout.setOnClickListener(view -> {
            Intent intent = new Intent(DashboardActivity.this, LoginActivity.class);
            // Clear the history stack so "Back" button doesn't work
            intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
            startActivity(intent);
        });

        // 3. Setup RecyclerView
        recyclerView = findViewById(R.id.recyclerView);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        secretFiles = new ArrayList<>();
        adapter = new SecretAdapter(secretFiles);
        recyclerView.setAdapter(adapter);
    }

    @Override
    protected void onResume() {
        super.onResume();
        loadSecrets();
    }

    private void loadSecrets() {
        secretFiles.clear();
        File directory = getFilesDir();
        File[] files = directory.listFiles();

        if (files != null) {
            for (File file : files) {
                if (file.getName().endsWith(".txt")) {
                    String niceName = file.getName().replace(".txt", "");
                    secretFiles.add(niceName);
                }
            }
        }
        adapter.notifyDataSetChanged();
    }
}