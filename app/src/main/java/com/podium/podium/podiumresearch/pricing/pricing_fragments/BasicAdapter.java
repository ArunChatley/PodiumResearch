package com.podium.podium.podiumresearch.pricing.pricing_fragments;

import android.content.Context;
import android.support.annotation.NonNull;
import android.support.v7.widget.RecyclerView;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TabHost;
import android.widget.TextView;
import android.widget.Toast;

import com.podium.podium.podiumresearch.R;

import java.util.ArrayList;

public class BasicAdapter extends RecyclerView.Adapter<BasicAdapter.MyViewHolder> {
    private Context context;
    private ArrayList<Basic_Model> basic_models;
    private LayoutInflater layoutInflater;
    private TabHost tb_basic;
    TabHost.TabSpec tabSpec_basic,tabSpec_fo;


    public BasicAdapter() {
    }

    public BasicAdapter(Context context, ArrayList<Basic_Model> basic_models) {
        this.context = context;
        this.basic_models = basic_models;
        this.layoutInflater = LayoutInflater.from(context);
    }

    @Override
    public MyViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {

        View view = layoutInflater.inflate(R.layout.rv_basic_items, null, false);
        BasicAdapter.MyViewHolder myViewHolder=new BasicAdapter.MyViewHolder(view);
        return myViewHolder;
    }

    @Override
    public void onBindViewHolder(MyViewHolder holder, int position) {

        holder.txt_header.setText(basic_models.get(position).getSubcategory());
        holder.txt_details.setText(basic_models.get(position).getDetails());
        holder.txt_monthly.setText(basic_models.get(position).getP_Monthly());
        holder.txt_quaterly.setText(basic_models.get(position).getP_Quaterly());
        holder.txt_half_yearly.setText(basic_models.get(position).getP_HalfYearly());
        holder.txt_yearly.setText(basic_models.get(position).getP_Yearly());
        holder.txt_call.setText(basic_models.get(position).getMedium());
        holder.txt_nifty.setText(basic_models.get(position).getSample());
        holder.txt_feature.setText(basic_models.get(position).getFeatures());


    }
   @Override
    public int getItemCount() {
       //Toast.makeText(context, "basic_adapter"+basic_models.size(), Toast.LENGTH_SHORT).show();
        return basic_models.size();
    }
    public class MyViewHolder extends RecyclerView.ViewHolder {
        TextView txt_header,txt_risk_type,txt_details,txt_monthly,txt_quaterly,txt_half_yearly,txt_yearly,txt_call,txt_nifty,txt_feature;



        public MyViewHolder(View view) {
            super(view);
            txt_header=view.findViewById(R.id.txt_header);
            txt_details=view.findViewById(R.id.txt_details);
            txt_risk_type=view.findViewById(R.id.txt_risktype);
            txt_monthly=view.findViewById(R.id.txt_monthly);
            txt_quaterly=view.findViewById(R.id.txt_quaterly);
            txt_half_yearly=view.findViewById(R.id.txt_half_yearly);
            txt_yearly=view.findViewById(R.id.txt_yearly);
            txt_call=view.findViewById(R.id.txt_call);
            txt_nifty=view.findViewById(R.id.txt_nifty);
            txt_feature=view.findViewById(R.id.txt_feature);
            selfDriveTabHost_stock(view);
        }
    }

    private void selfDriveTabHost_stock(View view) {
        tb_basic = view.findViewById(R.id.tabhost_basic);
        tb_basic.setup();
        tabSpec_basic = tb_basic.newTabSpec("Premium");
        tabSpec_basic.setIndicator("Premium");
        tabSpec_basic.setContent(R.id.tab_pricing_basic);
        tb_basic.addTab(tabSpec_basic);
        tb_basic.setOnTabChangedListener(new TabHost.OnTabChangeListener() {
            @Override
            public void onTabChanged(String tabId) {

            }
        });


        ((TextView) tb_basic.getTabWidget().getChildAt(0).findViewById(android.R.id.title)).setTextSize(12);


        //Second tab
        tabSpec_basic = tb_basic.newTabSpec("Medium");
        tabSpec_basic.setIndicator("Medium");
        tabSpec_basic.setContent(R.id.tab_medium);
        tb_basic.addTab(tabSpec_basic);
        ((TextView) tb_basic.getTabWidget().getChildAt(1).findViewById(android.R.id.title)).setTextSize(12);

        tabSpec_basic = tb_basic.newTabSpec("Sample");
        tabSpec_basic.setIndicator("Sample");
        tabSpec_basic.setContent(R.id.tab_sample);
        tb_basic.addTab(tabSpec_basic);
        ((TextView) tb_basic.getTabWidget().getChildAt(2).findViewById(android.R.id.title)).setTextSize(12);

        tabSpec_basic = tb_basic.newTabSpec("Features");
        tabSpec_basic.setIndicator("Features");
        tabSpec_basic.setContent(R.id.tab_features);
        tb_basic.addTab(tabSpec_basic);
        ((TextView) tb_basic.getTabWidget().getChildAt(3).findViewById(android.R.id.title)).setTextSize(12);
    }
}
