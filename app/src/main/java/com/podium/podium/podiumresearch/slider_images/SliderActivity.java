package com.podium.podium.podiumresearch.slider_images;

import android.content.Intent;
import android.support.v4.view.ViewPager;
import android.support.v7.app.AppCompatActivity;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import com.podium.podium.podiumresearch.R;
import com.podium.podium.podiumresearch.first_page_activity.FirstPageActivity;

public class SliderActivity extends AppCompatActivity {
    private Button btn_skip,btn_next;
   private Integer image_index=0;
    private int[] sliderImageId = new int[]{
            R.drawable.pageone, R.drawable.pagetwo, R.drawable.pagethree
    };
    private ViewPager mViewPager;

    @Override
    protected void onCreate(Bundle savedInstanceState) {

        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_slider);
        mViewPager = (ViewPager) findViewById(R.id.pager);
        btn_skip=findViewById(R.id.btn_skip);
        btn_next=findViewById(R.id.btn_next);

        ImageAdapter adapterView = new ImageAdapter(this,image_index,sliderImageId);
        mViewPager.setAdapter(adapterView);
        btn_skip.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(SliderActivity.this,FirstPageActivity.class));
                finish();
            }
        });
        btn_next.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                image_index=image_index+1;
                if (image_index < sliderImageId.length) {
                    mViewPager.setCurrentItem(image_index);
                }
                else{
                    startActivity(new Intent(SliderActivity.this,FirstPageActivity.class));
                    finish();
                }

            }
        });
    }
}
