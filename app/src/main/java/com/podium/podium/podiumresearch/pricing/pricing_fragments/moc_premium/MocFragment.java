package com.podium.podium.podiumresearch.pricing.pricing_fragments.moc_premium;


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
public class MocFragment extends Fragment {
    private RequestQueue requestQueue;
    private String moc_subcategory,moc_details,moc_P_Monthly,moc_P_Quaterly,moc_P_HalfYearly,moc_P_Yearly,moc_Medium,moc_Sample,
            moc_Features;
    private RecyclerView rv_moc;
    private ArrayList<Moc_Model> moc_models=new ArrayList<>();

    public MocFragment() {
        // Required empty public constructor
    }


    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View view=inflater.inflate(R.layout.fragment_moc, container, false);
        rv_moc=view.findViewById(R.id.rv_mcx);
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


                        moc_subcategory=pricingObj.getString("subcategory");
                        moc_details= pricingObj.getString("details");
                        moc_P_Monthly= pricingObj.getString("P_Monthly");

                        moc_P_Quaterly= pricingObj.getString("P_Quaterly");
                        moc_P_HalfYearly= pricingObj.getString("P_HalfYearly");
                        moc_P_Yearly= pricingObj.getString("P_Yearly");
                        moc_Medium=pricingObj.getString("Medium");
                        moc_Sample=pricingObj.getString("Sample");
                        moc_Features=pricingObj.getString("Features");
                        MocAdapter BasicAdapter = new MocAdapter(getContext(),Item_List());
                        rv_moc.setLayoutManager(new LinearLayoutManager(getContext(), LinearLayout.VERTICAL, false));
                        rv_moc.setAdapter(BasicAdapter);
                    }
                }catch(Exception ex){
                    dialog.hide();
                }
            }
        }, new Response.ErrorListener() {
            @Override
            public void onErrorResponse(VolleyError error) {
                dialog.hide();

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
                params.put("catagory", "MCXPremium");
                return params;
            }

        };
        requestQueue.add(stringRequest);
    }
    private ArrayList<Moc_Model> Item_List() {

        Moc_Model model=new Moc_Model(moc_subcategory,moc_details,moc_P_Monthly,moc_P_Quaterly,moc_P_HalfYearly,
                moc_P_Yearly,moc_Medium,moc_Sample,moc_Features);
                moc_models.add(model);
        Log.d("TAG","ARRAY SIZE"+moc_models.size());

        return moc_models;
    }


}
