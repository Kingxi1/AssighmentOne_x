package com.example.assignmentone_myapplication;

import android.content.res.Resources;
import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class DetailActivity extends AppCompatActivity {

    // 主界面传入的 index (0 = Facilities, 1 = Events, 2 = Clubs, 3 = Support)
    public static final String EXTRA_INDEX = "index";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detail);   // 对应你的 XML 布局

        // ① 找控件
        ImageView imgHeader       = findViewById(R.id.imgHeader);
        TextView tvHeaderTitle    = findViewById(R.id.tvHeaderTitle);
        TextView tvSectionTitle   = findViewById(R.id.tvSectionTitle);
        TextView tvContent        = findViewById(R.id.tvContent);

        // ② 获取 index（容错处理）
        int index = getIntent().getIntExtra(EXTRA_INDEX, 0);
        if (index < 0) index = 0;
        if (index > 3) index = 3;

        // ③ 读取 array.xml 的内容
        Resources res = getResources();
        String[] imageNames = res.getStringArray(R.array.string_array_images);
        String[] titles     = res.getStringArray(R.array.string_array_titles);
        String[] contents   = res.getStringArray(R.array.string_array_content);

        // ④ 设置顶部图片
        String imgName = imageNames[index].trim();   // e.g. "img_btn_facilities"
        int drawableId = getResources().getIdentifier(
                imgName,
                "drawable",
                getPackageName()
        );
        if (drawableId != 0) {
            imgHeader.setImageResource(drawableId);
        }

        // ⑤ 设置标题（横幅大标题 + 内容卡片的标题）
        String title = titles[index].trim();
        tvHeaderTitle.setText(title);
        tvSectionTitle.setText(title);

        // ⑥ 设置正文（把 \n 转为真正换行）
        String body = contents[index].replace("\\n", "\n").trim();
        tvContent.setText(body);
    }
}
