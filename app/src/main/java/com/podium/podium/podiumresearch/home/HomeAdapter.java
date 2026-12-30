package com.podium.podium.podiumresearch.home;

import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.PorterDuff;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import com.podium.podium.podiumresearch.HNI.HNIActivity;
import com.podium.podium.podiumresearch.R;
import com.podium.podium.podiumresearch.about_us.AboutUsActivity;
import com.podium.podium.podiumresearch.more.MoreActivity;
import com.podium.podium.podiumresearch.my_profile.MyProfileActivity;
import com.podium.podium.podiumresearch.pay_online.PayOnlineActivity;
import com.podium.podium.podiumresearch.paytm.PaytmActivity;
import com.podium.podium.podiumresearch.pricing.PricingActivity;
import com.podium.podium.podiumresearch.services.services_page.ServicesActivity;


public class HomeAdapter extends BaseAdapter {
    String[] title = {"Home", "My Profile", "About Us",
            "Services", "HNI", "Pricing",
            "Pay Online", "More"};
    Integer[] img;
    private Context mContext;

    public HomeAdapter(Context mContext) {
        this.mContext = mContext;
    }

    @Override
    public int getCount() {
        return mThumbIds.length;
    }

    @Override
    public Object getItem(int position) {
        return null;
    }

    @Override
    public long getItemId(int position) {
        return 0;
    }

    @Override
    public View getView(final int position, View convertView, ViewGroup parent) {
        ImageView imageView;
        TextView titleText;
        LinearLayout ll_main;
        final Integer pos;
        View v = LayoutInflater.from(parent.getContext()).inflate(R.layout.grid_items, parent, false);
        imageView = v.findViewById(R.id.imageview);
        titleText = v.findViewById(R.id.titleText);
        ll_main = v.findViewById(R.id.ll_main);
        imageView.setImageResource(mThumbIds[position]);
        titleText.setText(title[position]);
        pos = position;
        //imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
        //imageView.setLayoutParams(new GridView.LayoutParams(80, 80));

        Resources res = mContext.getResources();
        final int newColor = res.getColor(R.color.md_teal_400);
        imageView.setColorFilter(newColor, PorterDuff.Mode.SRC_ATOP);

        ll_main.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (TextUtils.equals(title[pos], "About Us")) {
                    mContext.startActivity(new Intent(mContext, AboutUsActivity.class));

                } else if (TextUtils.equals(title[pos], "Services")) {
                    mContext.startActivity(new Intent(mContext, ServicesActivity.class));

                } else if (TextUtils.equals(title[pos], "Pay Online")) {
                    mContext.startActivity(new Intent(mContext, PaytmActivity.class));

                } else if (TextUtils.equals(title[pos], "My Profile")) {
                    mContext.startActivity(new Intent(mContext, MyProfileActivity.class));

                } else if (TextUtils.equals(title[pos], "HNI")) {
                    mContext.startActivity(new Intent(mContext, HNIActivity.class));

                } else if (TextUtils.equals(title[pos], "Pricing")) {
                    mContext.startActivity(new Intent(mContext, PricingActivity.class));

                } else if (TextUtils.equals(title[pos], "More")) {
                    mContext.startActivity(new Intent(mContext, MoreActivity.class));

                }

//                Intent intent=new Intent(mContext,SubCategory.class);
//                mContext.startActivity(intent);

            }
        });
        return v;

    }

    public Integer[] mThumbIds = {
            R.drawable.home_icon,
            R.drawable.user_icon,
            R.drawable.aboutus_icon,

            R.drawable.premium_service,
            R.drawable.world_icon,
            R.drawable.rupee_icon,

            R.drawable.phone_icon,
            R.drawable.more_icon,


    };
}
