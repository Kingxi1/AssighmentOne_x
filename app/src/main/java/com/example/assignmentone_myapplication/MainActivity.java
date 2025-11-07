package com.example.assignmentone_myapplication;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
    }

    // Called by 4 tiles via android:onClick on each cell
    public void onTileClicked(View v) {
        int index = 0; // default
        int id = v.getId();
        if (id == R.id.cellFacilities) index = 0;
        else if (id == R.id.cellEvents) index = 1;
        else if (id == R.id.cellClubs) index = 2;
        else if (id == R.id.cellSupport) index = 3;

        Intent intent = new Intent(this, DetailActivity.class);
        intent.putExtra(DetailActivity.EXTRA_INDEX, index);
        startActivity(intent);
    }
}
