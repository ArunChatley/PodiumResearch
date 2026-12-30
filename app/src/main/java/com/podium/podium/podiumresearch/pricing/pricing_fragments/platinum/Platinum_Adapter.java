package com.podium.podium.podiumresearch.pricing.pricing_fragments.platinum;

import android.content.Context;
import android.support.annotation.NonNull;
import android.support.v7.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TabHost;
import android.widget.TextView;

import com.podium.podium.podiumresearch.R;
import com.podium.podium.podiumresearch.pricing.pricing_fragments.Basic_Model;

import java.util.ArrayList;

public class Platinum_Adapter extends RecyclerView.Adapter<Platinum_Adapter.MyViewHolder> {

    private Context context;
    private ArrayList<Platinum_Model> platinum_models;
    private LayoutInflater layoutInflater;
    private TabHost tb_platinum;
    TabHost.TabSpec tabSpec_platinum,tabSpec_fo;

    public Platinum_Adapter(Context context, ArrayList<Platinum_Model> platinum_models) {
        this.context = context;
        this.platinum_models = platinum_models;
        this.layoutInflater = LayoutInflater.from(context);
    }

    @Override
    public MyViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        View view=layoutInflater.inflate(R.layout.rv_basic_items, null, false);
        Platinum_Adapter.MyViewHolder myViewHolder=new Platinum_Adapter.MyViewHolder(view);
        return myViewHolder;

    }

    @Override
    public void onBindViewHolder(MyViewHolder holder, int position) {
        holder.txt_header.setText(platinum_models.get(position).getPlatinum_subcategory());
        holder.txt_details.setText(platinum_models.get(position).getPlatinum_details());
        holder.txt_monthly.setText(platinum_models.get(position).getPlatinum_P_Monthly());
        holder.txt_quaterly.setText(platinum_models.get(position).getPlatinum_P_Quaterly());
        holder.txt_half_yearly.setText(platinum_models.get(position).getPlatinum_P_HalfYearly());
        holder.txt_yearly.setText(platinum_models.get(position).getPlatinum_P_Yearly());
        holder.txt_call.setText(platinum_models.get(position).getPlatinum_Medium());
        holder.txt_nifty.setText(platinum_models.get(position).getPlatinum_Sample());
        holder.txt_feature.setText(platinum_models.get(position).getPlatinum_Features());
    }

    @Override
    public int getItemCount() {
        return platinum_models.size();
    }

    public class MyViewHolder  extends RecyclerView.ViewHolder{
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
        tb_platinum = view.findViewById(R.id.tabhost_basic);
        tb_platinum.setup();
        tabSpec_platinum = tb_platinum.newTabSpec("Premium");
        tabSpec_platinum.setIndicator("Premium");
        tabSpec_platinum.setContent(R.id.tab_pricing_basic);
        tb_platinum.addTab(tabSpec_platinum);
        tb_platinum.setOnTabChangedListener(new TabHost.OnTabChangeListener() {
            @Override
            public void onTabChanged(String tabId) {

            }
        });


        ((TextView) tb_platinum.getTabWidget().getChildAt(0).findViewById(android.R.id.title)).setTextSize(12);


        //Second tab
        tabSpec_platinum = tb_platinum.newTabSpec("Medium");
        tabSpec_platinum.setIndicator("Medium");
        tabSpec_platinum.setContent(R.id.tab_medium);
        tb_platinum.addTab(tabSpec_platinum);
        ((TextView) tb_platinum.getTabWidget().getChildAt(1).findViewById(android.R.id.title)).setTextSize(12);

        tabSpec_platinum = tb_platinum.newTabSpec("Sample");
        tabSpec_platinum.setIndicator("Sample");
        tabSpec_platinum.setContent(R.id.tab_sample);
        tb_platinum.addTab(tabSpec_platinum);
        ((TextView) tb_platinum.getTabWidget().getChildAt(2).findViewById(android.R.id.title)).setTextSize(12);

        tabSpec_platinum = tb_platinum.newTabSpec("Features");
        tabSpec_platinum.setIndicator("Features");
        tabSpec_platinum.setContent(R.id.tab_features);
        tb_platinum.addTab(tabSpec_platinum);
        ((TextView) tb_platinum.getTabWidget().getChildAt(3).findViewById(android.R.id.title)).setTextSize(12);
    }
}
