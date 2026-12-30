package com.podium.podium.podiumresearch.pricing.pricing_fragments.moc_premium;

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

public class MocAdapter extends RecyclerView.Adapter<MocAdapter.MyViewHolder> {
    private Context context;
    private ArrayList<Moc_Model> moc_models;
    private LayoutInflater layoutInflater;
    private TabHost tb_mcx;
    TabHost.TabSpec tabSpec_mcx,tabSpec_fo;

    public MocAdapter(Context context, ArrayList<Moc_Model> moc_models) {
        this.context = context;
        this.moc_models = moc_models;
        this.layoutInflater = LayoutInflater.from(context);
    }

    @Override
    public MyViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        View view=layoutInflater.inflate(R.layout.rv_basic_items, null, false);
        MocAdapter.MyViewHolder myViewHolder=new MocAdapter.MyViewHolder(view);
        return myViewHolder;
    }

    @Override
    public void onBindViewHolder( MyViewHolder holder, int position) {
        holder.txt_header.setText(moc_models.get(position).getMoc_subcategory());
        holder.txt_details.setText(moc_models.get(position).getMoc_details());
        holder.txt_monthly.setText(moc_models.get(position).getMoc_P_Monthly());
        holder.txt_quaterly.setText(moc_models.get(position).getMoc_P_Quaterly());
        holder.txt_half_yearly.setText(moc_models.get(position).getMoc_P_HalfYearly());
        holder.txt_yearly.setText(moc_models.get(position).getMoc_P_Yearly());
        holder.txt_call.setText(moc_models.get(position).getMoc_Medium());
        holder.txt_nifty.setText(moc_models.get(position).getMoc_Sample());
        holder.txt_feature.setText(moc_models.get(position).getMoc_Features());
    }

    @Override
    public int getItemCount() {
        return moc_models.size();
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
        tb_mcx = view.findViewById(R.id.tabhost_mcx);
        tb_mcx.setup();
        tabSpec_mcx = tb_mcx.newTabSpec("Premium");
        tabSpec_mcx.setIndicator("Premium");
        tabSpec_mcx.setContent(R.id.tab_pricing_mcx);
        tb_mcx.addTab(tabSpec_mcx);
        tb_mcx.setOnTabChangedListener(new TabHost.OnTabChangeListener() {
            @Override
            public void onTabChanged(String tabId) {

            }
        });


        ((TextView) tb_mcx.getTabWidget().getChildAt(0).findViewById(android.R.id.title)).setTextSize(12);


        //Second tab
        tabSpec_mcx = tb_mcx.newTabSpec("Medium");
        tabSpec_mcx.setIndicator("Medium");
        tabSpec_mcx.setContent(R.id.tab_medium);
        tb_mcx.addTab(tabSpec_mcx);
        ((TextView) tb_mcx.getTabWidget().getChildAt(1).findViewById(android.R.id.title)).setTextSize(12);

        tabSpec_mcx = tb_mcx.newTabSpec("Sample");
        tabSpec_mcx.setIndicator("Sample");
        tabSpec_mcx.setContent(R.id.tab_sample);
        tb_mcx.addTab(tabSpec_mcx);
        ((TextView) tb_mcx.getTabWidget().getChildAt(2).findViewById(android.R.id.title)).setTextSize(12);

        tabSpec_mcx = tb_mcx.newTabSpec("Features");
        tabSpec_mcx.setIndicator("Features");
        tabSpec_mcx.setContent(R.id.tab_features);
        tb_mcx.addTab(tabSpec_mcx);
        ((TextView) tb_mcx.getTabWidget().getChildAt(3).findViewById(android.R.id.title)).setTextSize(12);
    }

}
