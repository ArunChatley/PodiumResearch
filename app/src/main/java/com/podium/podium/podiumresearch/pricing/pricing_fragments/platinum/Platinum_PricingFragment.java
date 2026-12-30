package com.podium.podium.podiumresearch.pricing.pricing_fragments.platinum;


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
import com.podium.podium.podiumresearch.pricing.pricing_fragments.Basic_Model;


import org.json.JSONArray;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/**
 * A simple {@link Fragment} subclass.
 */
public class Platinum_PricingFragment extends Fragment {
    private RequestQueue requestQueue;
    private String platinum_subcategory,platinum_details,platinum_P_Monthly,platinum_P_Quaterly,platinum_P_HalfYearly,
            platinum_P_Yearly,platinum_Medium,platinum_Sample,platinum_Features;
    private RecyclerView rv_platinum;
    private ArrayList<Platinum_Model> platinum_models=new ArrayList<>();

    public Platinum_PricingFragment() {
        // Required empty public constructor
    }


    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        View view=inflater.inflate(R.layout.fragment_basic_pricing, container, false);
        rv_platinum=view.findViewById(R.id.rv_platinum);

        requestQueue=Volley.newRequestQueue(getContext());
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


                        platinum_subcategory=pricingObj.getString("subcategory");
                        platinum_details= pricingObj.getString("details");
                        platinum_P_Monthly= pricingObj.getString("P_Monthly");

                        platinum_P_Quaterly= pricingObj.getString("P_Quaterly");
                        platinum_P_HalfYearly= pricingObj.getString("P_HalfYearly");
                        platinum_P_Yearly= pricingObj.getString("P_Yearly");
                        platinum_Medium=pricingObj.getString("Medium");
                        platinum_Sample=pricingObj.getString("Sample");
                        platinum_Features=pricingObj.getString("Features");
                        Platinum_Adapter platinum_adapter = new Platinum_Adapter(getContext(),Item_List());
                        rv_platinum.setLayoutManager(new LinearLayoutManager(getContext(), LinearLayout.VERTICAL, false));
                        rv_platinum.setAdapter(platinum_adapter);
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
                params.put("catagory", "Platinum");
                return params;
            }

        };
        requestQueue.add(stringRequest);
    }
    private ArrayList<Platinum_Model> Item_List() {

        Platinum_Model model=new Platinum_Model(platinum_subcategory,platinum_details,platinum_P_Monthly,platinum_P_Quaterly,
                platinum_P_HalfYearly,platinum_P_Yearly,platinum_Medium,platinum_Sample,platinum_Features);
        platinum_models.add(model);
        Log.d("TAG","ARRAY SIZE"+platinum_models.size());

        return platinum_models;
    }

}
