package com.podium.podium.podiumresearch.pricing.pricing_fragments.rhodium;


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

import org.json.JSONArray;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/**
 * A simple {@link Fragment} subclass.
 */
public class Rhodium_Fragment extends Fragment {
    private RequestQueue requestQueue;
    private String rhodium_subcategory,rhodium_details,rhodium_P_Monthly,rhodium_P_Quaterly,rhodium_P_HalfYearly,
            rhodium_P_Yearly,rhodium_Medium,rhodium_Sample,rhodium_Features;
    private RecyclerView rv_basic;

    private ArrayList<Rhodium_Model> rhodium_models=new ArrayList<>();


    public Rhodium_Fragment() {
        // Required empty public constructor
    }


    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment

        View view=inflater.inflate(R.layout.fragment_rhodium, container, false);

        rv_basic=view.findViewById(R.id.rv_rhodium);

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
                    //String status = object.getString("status");
                    String msg = object.getString("msg");
                    Toast.makeText(getContext(), msg.toString(), Toast.LENGTH_SHORT).show();
                    for(int i=0;i<array.length();i++){

                        JSONObject pricingObj = array.getJSONObject(i);


                        rhodium_subcategory=pricingObj.getString("subcategory");
                        rhodium_details= pricingObj.getString("details");
                        rhodium_P_Monthly= pricingObj.getString("P_Monthly");

                        rhodium_P_Quaterly= pricingObj.getString("P_Quaterly");
                        rhodium_P_HalfYearly= pricingObj.getString("P_HalfYearly");
                        rhodium_P_Yearly= pricingObj.getString("P_Yearly");
                        rhodium_Medium=pricingObj.getString("Medium");
                        rhodium_Sample=pricingObj.getString("Sample");
                        rhodium_Features=pricingObj.getString("Features");
                        Rhodium_Adapter rhodium_adapter = new Rhodium_Adapter(getContext(),Item_List());

                        rv_basic.setLayoutManager(new LinearLayoutManager(getContext(), LinearLayout.VERTICAL, false));
                        rv_basic.setAdapter(rhodium_adapter);
                    }
                }catch(Exception ex){
                    dialog.hide();
                }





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
                params.put("catagory", "Rhodium");
                return params;
            }

        };
        requestQueue.add(stringRequest);

//       StringRequest stringRequest=new StringRequest(Request.Method.POST, Api_Url.PRICING_URL, new Response.Listener<String>() {
//           @Override
//           public void onResponse(String response) {
//
//           Log.d("TAG","Test"+response);
//           }
//       }, new Response.ErrorListener() {
//           @Override
//           public void onErrorResponse(VolleyError error) {
//
//           }
//       }){
//           @Override
//           public Map<String, String> getHeaders()throws AuthFailureError {
//               Map<String, String> params = new HashMap<String, String>();
//               params.put("Authorization", "Basic YWRtaW46MTIzNA==");
//               return params;
//           }
//           @Override
//           protected Map<String, String> getParams() {
//
//               Map<String, String> params = new HashMap<String, String>();
//               params.put("catagory", "Basic");
//               return params;
//           }
//
//       };
//       requestQueue.add(stringRequest);
    }
    private ArrayList<Rhodium_Model> Item_List() {

        Rhodium_Model model=new Rhodium_Model(rhodium_subcategory,rhodium_details,rhodium_P_Monthly,rhodium_P_Quaterly,
                rhodium_P_HalfYearly,rhodium_P_Yearly,rhodium_Medium,rhodium_Sample,rhodium_Features);
        rhodium_models.add(model);
        Log.d("TAG","ARRAY SIZE"+rhodium_models.size());

        return rhodium_models;
    }

}
