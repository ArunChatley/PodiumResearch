package com.podium.podium.podiumresearch.pricing.pricing_fragments.premium;


import android.app.ProgressDialog;
import android.os.Bundle;
import android.support.v4.app.Fragment;
import android.support.v7.widget.LinearLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TabHost;
import android.widget.TextView;
import android.widget.Toast;

import com.android.volley.AuthFailureError;
import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.StringRequest;
import com.android.volley.toolbox.Volley;
import com.podium.podium.podiumresearch.R;
import com.podium.podium.podiumresearch.api.Api_Url;
import com.podium.podium.podiumresearch.pricing.pricing_fragments.BasicAdapter;
import com.podium.podium.podiumresearch.pricing.pricing_fragments.Basic_Model;

import org.json.JSONArray;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/**
 * A simple {@link Fragment} subclass.
 */
public class Premium_PricingFragment extends Fragment {
    private RequestQueue requestQueue;
    private String premium_subcategory,premium_details,premium_P_Monthly,premium_P_Quaterly,premium_P_HalfYearly,
            premium_P_Yearly,premium_Medium,premium_Sample,premium_Features;
    private RecyclerView rv_premium_;

    private ArrayList<Premium_Model> premium_models=new ArrayList<>();
    public Premium_PricingFragment() {
        // Required empty public constructor
    }


    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        View view=inflater.inflate(R.layout.fragment_premium_pricing, container, false);
        rv_premium_=view.findViewById(R.id.rv_premium);
        requestQueue=Volley.newRequestQueue(getContext());
        pricing_services();
        return view;
    }
    public void pricing_services(){
        final ProgressDialog dialog = new ProgressDialog(getContext(), ProgressDialog.THEME_HOLO_DARK);
        dialog.setProgressStyle(ProgressDialog.STYLE_SPINNER);
        dialog.setTitle("Please wait");
        dialog.setMessage("Loading ... ");
        dialog.show();

        StringRequest stringRequest=new StringRequest(Request.Method.POST, Api_Url.PRICING_URL, new Response.Listener<String>() {
            @Override
            public void onResponse(String response) {

                try{
                    dialog.hide();
                    JSONObject object = new JSONObject(response);
                    JSONArray array = object.getJSONArray("Pricing");
                    String msg = object.getString("msg");
                    Toast.makeText(getContext(), msg.toString(), Toast.LENGTH_SHORT).show();
                    for(int i=0;i<array.length();i++){

                        JSONObject pricingObj = array.getJSONObject(i);
                        premium_subcategory=pricingObj.getString("subcategory");
                        premium_details= pricingObj.getString("details");
                        premium_P_Monthly= pricingObj.getString("P_Monthly");
                        premium_P_Quaterly= pricingObj.getString("P_Quaterly");
                        premium_P_HalfYearly= pricingObj.getString("P_HalfYearly");
                        premium_P_Yearly= pricingObj.getString("P_Yearly");
                        premium_Medium=pricingObj.getString("Medium");
                        premium_Sample=pricingObj.getString("Sample");
                        premium_Features=pricingObj.getString("Features");
                        PremiumAdapter premiumAdapter = new PremiumAdapter(getContext(),Item_List());
                        rv_premium_.setLayoutManager(new LinearLayoutManager(getContext(), LinearLayout.VERTICAL, false));
                        rv_premium_.setAdapter(premiumAdapter);
                    }
                }catch(Exception ex){
                    dialog.hide();
                }


               // Toast.makeText(getContext(), "Response"+response, Toast.LENGTH_SHORT).show();


            }
        }, new Response.ErrorListener() {
            @Override
            public void onErrorResponse(VolleyError error) {
                dialog.hide();
               // Log.d("TAG","Response_Minakshi"+error);
            }
        }) {
            @Override
            public Map<String, String> getHeaders()throws AuthFailureError {
                Map<String, String> params = new HashMap<String, String>();
                params.put("Authorization", "Basic YWRtaW46MTIzNA==");
                return params;
            }
            @Override
            protected Map<String, String> getParams() {

                Map<String, String> params = new HashMap<String, String>();
                params.put("catagory", "Premium");
                return params;
            }

        };
        requestQueue.add(stringRequest);
    }

    private ArrayList<Premium_Model> Item_List() {

        Premium_Model model=new Premium_Model(premium_subcategory,premium_details,premium_P_Monthly,
                premium_P_Quaterly,premium_P_HalfYearly,premium_P_Yearly,premium_Medium,premium_Sample,premium_Features);
        premium_models.add(model);

        return premium_models;
    }
  }
