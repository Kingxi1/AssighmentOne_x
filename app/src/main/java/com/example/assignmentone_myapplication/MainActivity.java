package com.example.assignmentone_myapplication;

import android.os.Bundle;
import android.view.View;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.activity.EdgeToEdge;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
    }

    public void onTileClicked(View view) {
        int id = view.getId();

        if (id == R.id.cellFacilities) {
            Toast.makeText(this, "Facilities clicked", Toast.LENGTH_SHORT).show();

        } else if (id == R.id.cellEvents) {
            Toast.makeText(this, "Events clicked", Toast.LENGTH_SHORT).show();

        } else if (id == R.id.cellClubs) {
            Toast.makeText(this, "Clubs clicked", Toast.LENGTH_SHORT).show();

        } else if (id == R.id.cellSupport) {
            Toast.makeText(this, "Support clicked", Toast.LENGTH_SHORT).show();
        }
    }

}
