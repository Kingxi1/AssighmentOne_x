package com.example.assignmentone_myapplication;

import android.content.res.Resources;
import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class DetailActivity extends AppCompatActivity {

    public static final String EXTRA_INDEX = "index";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detail);

        ImageView imgHeader     = findViewById(R.id.imgHeader);
        ImageView ivHeaderIcon  = findViewById(R.id.ivHeaderIcon);
        TextView tvHeaderTitle  = findViewById(R.id.tvHeaderTitle);
        TextView tvSectionTitle = findViewById(R.id.tvSectionTitle);
        TextView tvContent      = findViewById(R.id.tvContent);

        // 获取并夹取 index（无 if/switch）
        int raw = getIntent().getIntExtra(EXTRA_INDEX, 0);
        int index = Math.max(0, Math.min(raw, 3));   // ← 一行完成边界处理

        Resources res   = getResources();
        String[] icons  = res.getStringArray(R.array.string_array_images);
        String[] titles = res.getStringArray(R.array.string_array_titles);
        String[] bodies = res.getStringArray(R.array.string_array_content);

        // 顶部背景
        imgHeader.setImageResource(R.drawable.img_main_banner);

        // 图标（无 if/switch；为 0 时相当于清空，不会崩）
        int iconId = getResources().getIdentifier(icons[index].trim(), "drawable", getPackageName());
        ivHeaderIcon.setImageResource(iconId);

        // 短标题（也可直接用 titles[index]，看你想不想和下方长标题一致）
        String[] shortTitles = {"Facilities", "Events", "Clubs", "Support"};
        tvHeaderTitle.setText(shortTitles[index]);

        // 长标题 + 正文
        tvSectionTitle.setText(titles[index].trim());
        tvContent.setText(bodies[index].replace("\\n", "\n").trim());
    }
}
