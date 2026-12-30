package com.podium.podium.podiumresearch.pricing.pricing_fragments.hni;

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

public class HniAdapter extends RecyclerView.Adapter<HniAdapter.MyViewHolder> {
    private Context context;
    private ArrayList<Hni_Model> hni_models;
    private LayoutInflater layoutInflater;
    private TabHost tb_hni;
    TabHost.TabSpec tabSpec_hni,tabSpec_fo;

    public HniAdapter(Context context, ArrayList<Hni_Model> hni_models) {
        this.context = context;
        this.hni_models = hni_models;
        this.layoutInflater = LayoutInflater.from(context);
    }

    @Override
    public MyViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        View view=layoutInflater.inflate(R.layout.rv_hni_items, null, false);
        HniAdapter.MyViewHolder myViewHolder=new HniAdapter.MyViewHolder(view);
        return myViewHolder;
    }

    @Override
    public void onBindViewHolder(MyViewHolder holder, int position) {
        holder.txt_header.setText(hni_models.get(position).getHni_subcategory());
        holder.txt_details.setText(hni_models.get(position).getHni_details());
        holder.txt_monthly.setText(hni_models.get(position).getHni_P_Monthly());
        holder.txt_quaterly.setText(hni_models.get(position).getHni_P_Quaterly());
        holder.txt_half_yearly.setText(hni_models.get(position).getHni_P_HalfYearly());
        holder.txt_yearly.setText(hni_models.get(position).getHni_P_Yearly());
        holder.txt_call.setText(hni_models.get(position).getHni_Medium());
        holder.txt_nifty.setText(hni_models.get(position).getHni_Sample());
        holder.txt_feature.setText(hni_models.get(position).getHni_Features());
    }

    @Override
    public int getItemCount() {
        return hni_models.size();
    }


    public class MyViewHolder extends RecyclerView.ViewHolder{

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
        tb_hni = view.findViewById(R.id.tabhost_mcx);
        tb_hni.setup();
        tabSpec_hni = tb_hni.newTabSpec("Premium");
        tabSpec_hni.setIndicator("Premium");
        tabSpec_hni.setContent(R.id.tab_pricing_mcx);
        tb_hni.addTab(tabSpec_hni);
        tb_hni.setOnTabChangedListener(new TabHost.OnTabChangeListener() {
            @Override
            public void onTabChanged(String tabId) {

            }
        });


        ((TextView) tb_hni.getTabWidget().getChildAt(0).findViewById(android.R.id.title)).setTextSize(12);


        //Second tab
        tabSpec_hni = tb_hni.newTabSpec("Medium");
        tabSpec_hni.setIndicator("Medium");
        tabSpec_hni.setContent(R.id.tab_medium);
        tb_hni.addTab(tabSpec_hni);
        ((TextView) tb_hni.getTabWidget().getChildAt(1).findViewById(android.R.id.title)).setTextSize(12);

        tabSpec_hni = tb_hni.newTabSpec("Sample");
        tabSpec_hni.setIndicator("Sample");
        tabSpec_hni.setContent(R.id.tab_sample);
        tb_hni.addTab(tabSpec_hni);
        ((TextView) tb_hni.getTabWidget().getChildAt(2).findViewById(android.R.id.title)).setTextSize(12);

        tabSpec_hni = tb_hni.newTabSpec("Features");
        tabSpec_hni.setIndicator("Features");
        tabSpec_hni.setContent(R.id.tab_features);
        tb_hni.addTab(tabSpec_hni);
        ((TextView) tb_hni.getTabWidget().getChildAt(3).findViewById(android.R.id.title)).setTextSize(12);
    }

}
