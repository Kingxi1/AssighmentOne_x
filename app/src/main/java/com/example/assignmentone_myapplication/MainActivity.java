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

    // Called when a tile is clicked
    public void onTileClicked(View v) {

        // Read index directly from tag (string → int)
        int index = Integer.parseInt(v.getTag().toString());

        Intent intent = new Intent(this, DetailActivity.class);
        intent.putExtra(DetailActivity.EXTRA_INDEX, index);
        startActivity(intent);
    }
}
