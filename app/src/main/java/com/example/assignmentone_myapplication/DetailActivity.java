package com.example.assignmentone_myapplication;

import android.content.res.Resources;
import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class DetailActivity extends AppCompatActivity {

    // Index from MainActivity: 0=Facilities, 1=Events, 2=Clubs, 3=Support
    public static final String EXTRA_INDEX = "index";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detail);

        // Find views
        ImageView imgHeader     = findViewById(R.id.imgHeader);     // fixed campus banner
        ImageView ivHeaderIcon  = findViewById(R.id.ivHeaderIcon);  // white icon (left)
        TextView tvHeaderTitle  = findViewById(R.id.tvHeaderTitle); // short title (right)
        TextView tvSectionTitle = findViewById(R.id.tvSectionTitle);// long title (card)
        TextView tvContent      = findViewById(R.id.tvContent);     // body text

        // Read index
        int index = getIntent().getIntExtra(EXTRA_INDEX, 0);
        if (index < 0) index = 0;
        if (index > 3) index = 3;

        // Arrays
        Resources res   = getResources();
        String[] icons  = res.getStringArray(R.array.string_array_images);
        String[] titles = res.getStringArray(R.array.string_array_titles);
        String[] bodies = res.getStringArray(R.array.string_array_content);

        // Header background
        imgHeader.setImageResource(R.drawable.img_main_banner);

        // Header icon
        int iconId = getResources().getIdentifier(icons[index].trim(), "drawable", getPackageName());
        if (iconId != 0) ivHeaderIcon.setImageResource(iconId);

        // Short header title (as per figures)
        String[] shortTitles = {"Facilities", "Events", "Clubs", "Support"};
        tvHeaderTitle.setText(shortTitles[index]);

        // Long title + body
        tvSectionTitle.setText(titles[index].trim());
        tvContent.setText(bodies[index].replace("\\n", "\n").trim());
    }
}
