package com.podium.podium.podiumresearch.home;

import android.content.res.Resources;
import android.graphics.PorterDuff;
import android.support.v7.app.AppCompatActivity;
import android.os.Bundle;
import android.widget.GridView;
import android.widget.ImageView;

import com.podium.podium.podiumresearch.R;

public class HomeActivity extends AppCompatActivity {
//    final int newColor = res.getColor(R.color.new_color);
//image.setColorFilter(newColor, Mode.SRC_ATOP);
    ImageView img_icon;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_home2);
        GridView gridview = findViewById(R.id.gridview);
        gridview.setAdapter(new HomeAdapter(this));
       // img_icon=findViewById(R.id.img_icon);
//        Resources res = getApplicationContext().getResources();
//            final int newColor = res.getColor(R.color.design_default_color_primary);
//        img_icon.setColorFilter(newColor, PorterDuff.Mode.SRC_ATOP);
    }
}
