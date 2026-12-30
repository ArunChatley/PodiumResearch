package com.podium.podium.podiumresearch.pricing.pricing_fragments;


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
import com.podium.podium.podiumresearch.pricing.PricingActivity;

import org.json.JSONArray;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/**
 * A simple {@link Fragment} subclass.
 */
public class Basic_PricingFragment extends Fragment {

    private RequestQueue requestQueue;
    private String subcategory,details,P_Monthly,P_Quaterly,P_HalfYearly,P_Yearly,Medium,Sample,Features;
    private RecyclerView rv_basic;

private  ArrayList<Basic_Model> basic_models=new ArrayList<>();
    public Basic_PricingFragment() {
        // Required empty public constructor
    }



    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {

        // Inflate the layout for this fragment
        View view=inflater.inflate(R.layout.fragment_basic_pricing, container, false);

        rv_basic=view.findViewById(R.id.rv_basic);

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
                dialog.hide();
                try{
                    JSONObject object = new JSONObject(response);
                    JSONArray array = object.getJSONArray("Pricing");
                    String msg = object.getString("msg");
                    Toast.makeText(getContext(), msg.toString(), Toast.LENGTH_SHORT).show();
                    for(int i=0;i<array.length();i++){

                        JSONObject pricingObj = array.getJSONObject(i);


                        subcategory=pricingObj.getString("subcategory");
                        details= pricingObj.getString("details");
                        P_Monthly= pricingObj.getString("P_Monthly");

                        P_Quaterly= pricingObj.getString("P_Quaterly");
                        P_HalfYearly= pricingObj.getString("P_HalfYearly");
                        P_Yearly= pricingObj.getString("P_Yearly");
                        Medium=pricingObj.getString("Medium");
                        Sample=pricingObj.getString("Sample");
                        Features=pricingObj.getString("Features");
                        BasicAdapter BasicAdapter = new BasicAdapter(getContext(),Item_List());
                        rv_basic.setLayoutManager(new LinearLayoutManager(getContext(), LinearLayout.VERTICAL, false));
                        rv_basic.setAdapter(BasicAdapter);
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
                Log.d("TAG","Response_Minakshi"+error);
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
                params.put("catagory", "Basic");
                return params;
            }

        };
        requestQueue.add(stringRequest);
    }
    private ArrayList<Basic_Model> Item_List() {

        Basic_Model model=new Basic_Model(subcategory,details,P_Monthly,P_Quaterly,P_HalfYearly,P_Yearly,Medium,Sample,Features);
        basic_models.add(model);
       Log.d("TAG","ARRAY SIZE"+basic_models.size());

        return basic_models;
    }


}
