package com.podium.podium.podiumresearch;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.Handler;
import android.support.v7.app.AppCompatActivity;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.ImageView;
import android.widget.Toast;

import com.podium.podium.podiumresearch.UploadImage.CameraMainActivity;
import com.podium.podium.podiumresearch.first_page_activity.FirstPageActivity;
import com.podium.podium.podiumresearch.home.HomeActivity;
import com.podium.podium.podiumresearch.slider_images.SliderActivity;

public class SplashActivity extends AppCompatActivity {

    private ImageView img;
    private Animation animation;
    private  SharedPreferences sp;



    @Override
    protected void onCreate(Bundle savedInstanceState) {

        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_splash);


       // sp = getSharedPreferences("MyPrefs",MODE_PRIVATE);

        img=findViewById(R.id.imgLogo);


        new Handler().postDelayed(new Runnable() {
            @Override
            public void run()
            {
                startActivity(new Intent(SplashActivity.this,FirstPageActivity.class));
                   finish();

//                if(sp.getBoolean("IsLogin",false)){
//                    startActivity(new Intent(SplashActivity.this,FirstPageActivity.class));
//                    finish();
//                }
//                else{
//                    startActivity(new Intent(SplashActivity.this,HomeActivity.class));
//                    finish();
//                }

            }
        },3000);

    }
}
