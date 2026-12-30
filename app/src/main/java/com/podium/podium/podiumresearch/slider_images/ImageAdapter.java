package com.podium.podium.podiumresearch.slider_images;

import android.content.Context;
import android.support.annotation.NonNull;
import android.support.v4.view.PagerAdapter;
import android.support.v4.view.ViewPager;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;

import com.podium.podium.podiumresearch.R;

public class ImageAdapter extends PagerAdapter {
    Context mContext;
    Integer image_index;
     int[] sliderImageId;

    public ImageAdapter(Context mContext, Integer image_index, int[] sliderImageId) {
        this.mContext = mContext;
        this.image_index = image_index;
        this.sliderImageId = sliderImageId;
    }
    //    public ImageAdapter(Context mContext, Integer image_index) {
//        this.mContext = mContext;
//        this.image_index = image_index;
//        Log.d("TAG","Image_Index"+image_index);
//    }

    //    ImageAdapter(Context context) {
//        this.mContext = context;
//    }


    @Override
    public Object instantiateItem(ViewGroup container, int position) {
        ImageView imageView = new ImageView(mContext);

        imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
        imageView.setImageResource(sliderImageId[position]);
        ((ViewPager) container).addView(imageView, 0);
        return imageView;
    }

    @Override
    public void destroyItem(ViewGroup container, int position, Object object) {
        ((ViewPager) container).removeView((ImageView) object);
    }

    @Override
    public int getCount() {
        return sliderImageId.length;
    }

    @Override
    public boolean isViewFromObject(@NonNull View view, @NonNull Object o) {
        return view == ((ImageView) o);
    }
}
