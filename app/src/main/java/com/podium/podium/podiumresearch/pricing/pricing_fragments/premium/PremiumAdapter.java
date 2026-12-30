package com.podium.podium.podiumresearch.pricing.pricing_fragments.premium;

import android.content.Context;
import android.support.annotation.NonNull;
import android.support.v7.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TabHost;
import android.widget.TextView;

import com.podium.podium.podiumresearch.R;


import java.util.ArrayList;

public class PremiumAdapter extends RecyclerView.Adapter<PremiumAdapter.MyViewHolder> {
    private Context context;
    private ArrayList<Premium_Model> premium_models;
    private LayoutInflater layoutInflater;
    private TabHost tb_premium;
    TabHost.TabSpec tabSpec_premium,tabSpec_fo;

    public PremiumAdapter(Context context, ArrayList<Premium_Model> premium_models) {
        this.context = context;
        this.premium_models = premium_models;
        this.layoutInflater = LayoutInflater.from(context);
    }

    @Override
    public MyViewHolder onCreateViewHolder( ViewGroup viewGroup, int i) {

        View view = layoutInflater.inflate(R.layout.rv_premium_items, null, false);
        PremiumAdapter.MyViewHolder myViewHolder=new PremiumAdapter.MyViewHolder(view);
        return myViewHolder;
    }

    @Override
    public void onBindViewHolder(MyViewHolder holder, int position) {
        holder.txt_header.setText(premium_models.get(position).getPremium_subcategory());
        holder.txt_details.setText(premium_models.get(position).getPremium_details());
        holder.txt_monthly.setText(premium_models.get(position).getPremium_P_Monthly());
        holder.txt_quaterly.setText(premium_models.get(position).getPremium_P_Quaterly());
        holder.txt_half_yearly.setText(premium_models.get(position).getPremium_P_HalfYearly());
        holder.txt_yearly.setText(premium_models.get(position).getPremium_P_Yearly());
        holder.txt_call.setText(premium_models.get(position).getPremium_Medium());
        holder.txt_nifty.setText(premium_models.get(position).getPremium_Sample());
        holder.txt_feature.setText(premium_models.get(position).getPremium_Features());
    }

    @Override
    public int getItemCount() {
        return premium_models.size();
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
        tb_premium = view.findViewById(R.id.tabhost_premium);
        tb_premium.setup();
        tabSpec_premium = tb_premium.newTabSpec("Premium");
        tabSpec_premium.setIndicator("Premium");
        tabSpec_premium.setContent(R.id.tab_pricing_premium);
        tb_premium.addTab(tabSpec_premium);
        tb_premium.setOnTabChangedListener(new TabHost.OnTabChangeListener() {
            @Override
            public void onTabChanged(String tabId) {

            }
        });


        ((TextView) tb_premium.getTabWidget().getChildAt(0).findViewById(android.R.id.title)).setTextSize(12);
        tabSpec_premium = tb_premium.newTabSpec("Medium");
        tabSpec_premium.setIndicator("Medium");
        tabSpec_premium.setContent(R.id.tab_medium);
        tb_premium.addTab(tabSpec_premium);
        ((TextView) tb_premium.getTabWidget().getChildAt(1).findViewById(android.R.id.title)).setTextSize(12);

        tabSpec_premium = tb_premium.newTabSpec("Sample");
        tabSpec_premium.setIndicator("Sample");
        tabSpec_premium.setContent(R.id.tab_sample);
        tb_premium.addTab(tabSpec_premium);
        ((TextView) tb_premium.getTabWidget().getChildAt(2).findViewById(android.R.id.title)).setTextSize(12);

        tabSpec_premium = tb_premium.newTabSpec("Features");
        tabSpec_premium.setIndicator("Features");
        tabSpec_premium.setContent(R.id.tab_features);
        tb_premium.addTab(tabSpec_premium);
        ((TextView) tb_premium.getTabWidget().getChildAt(3).findViewById(android.R.id.title)).setTextSize(12);
    }
}
