package com.podium.podium.podiumresearch.pricing.pricing_fragments.rhodium;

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

public class Rhodium_Adapter extends RecyclerView.Adapter<Rhodium_Adapter.MyViewHolder> {

    private Context context;
    private ArrayList<Rhodium_Model> rhodium_models;
    private LayoutInflater layoutInflater;
    private TabHost tb_rhodium;
    TabHost.TabSpec tabSpec_rhodium,tabSpec_fo;

    public Rhodium_Adapter(Context context, ArrayList<Rhodium_Model> rhodium_models) {
        this.context = context;
        this.rhodium_models = rhodium_models;
        this.layoutInflater = LayoutInflater.from(context);
    }

    @Override
    public Rhodium_Adapter.MyViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        View view = layoutInflater.inflate(R.layout.rv_rhodium_items, null, false);
        Rhodium_Adapter.MyViewHolder myViewHolder=new Rhodium_Adapter.MyViewHolder(view);
        return myViewHolder;
}

    @Override
    public void onBindViewHolder(Rhodium_Adapter.MyViewHolder holder, int position) {

        holder.txt_header.setText(rhodium_models.get(position).getRhodium_subcategory());
        holder.txt_details.setText(rhodium_models.get(position).getRhodium_details());
        holder.txt_monthly.setText(rhodium_models.get(position).getRhodium_P_Monthly());
        holder.txt_quaterly.setText(rhodium_models.get(position).getRhodium_P_Quaterly());
        holder.txt_half_yearly.setText(rhodium_models.get(position).getRhodium_P_HalfYearly());
        holder.txt_yearly.setText(rhodium_models.get(position).getRhodium_P_Yearly());
        holder.txt_call.setText(rhodium_models.get(position).getRhodium_Medium());
        holder.txt_nifty.setText(rhodium_models.get(position).getRhodium_Sample());
        holder.txt_feature.setText(rhodium_models.get(position).getRhodium_Features());

    }

    @Override
    public int getItemCount() {
        return rhodium_models.size();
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
        tb_rhodium = view.findViewById(R.id.tabhost_rhodium);
        tb_rhodium.setup();
        tabSpec_rhodium = tb_rhodium.newTabSpec("Premium");
        tabSpec_rhodium.setIndicator("Premium");
        tabSpec_rhodium.setContent(R.id.tab_pricing_rhodium);
        tb_rhodium.addTab(tabSpec_rhodium);
        tb_rhodium.setOnTabChangedListener(new TabHost.OnTabChangeListener() {
            @Override
            public void onTabChanged(String tabId) {

            }
        });


        ((TextView) tb_rhodium.getTabWidget().getChildAt(0).findViewById(android.R.id.title)).setTextSize(12);


        //Second tab
        tabSpec_rhodium = tb_rhodium.newTabSpec("Medium");
        tabSpec_rhodium.setIndicator("Medium");
        tabSpec_rhodium.setContent(R.id.tab_medium);
        tb_rhodium.addTab(tabSpec_rhodium);
        ((TextView) tb_rhodium.getTabWidget().getChildAt(1).findViewById(android.R.id.title)).setTextSize(12);

        tabSpec_rhodium = tb_rhodium.newTabSpec("Sample");
        tabSpec_rhodium.setIndicator("Sample");
        tabSpec_rhodium.setContent(R.id.tab_sample);
        tb_rhodium.addTab(tabSpec_rhodium);
        ((TextView) tb_rhodium.getTabWidget().getChildAt(2).findViewById(android.R.id.title)).setTextSize(12);

        tabSpec_rhodium = tb_rhodium.newTabSpec("Features");
        tabSpec_rhodium.setIndicator("Features");
        tabSpec_rhodium.setContent(R.id.tab_features);
        tb_rhodium.addTab(tabSpec_rhodium);
        ((TextView) tb_rhodium.getTabWidget().getChildAt(3).findViewById(android.R.id.title)).setTextSize(12);
    }

}
