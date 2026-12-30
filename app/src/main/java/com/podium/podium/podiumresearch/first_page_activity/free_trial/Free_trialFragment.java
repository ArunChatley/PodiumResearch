package com.podium.podium.podiumresearch.first_page_activity.free_trial;


import android.app.ProgressDialog;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.support.v4.app.Fragment;
import android.text.TextUtils;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.Spinner;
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
import com.podium.podium.podiumresearch.home.HomeActivity;

import org.json.JSONArray;
import org.json.JSONObject;

import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/**
 * A simple {@link Fragment} subclass.
 */
public class Free_trialFragment extends Fragment {
    private RequestQueue mRequestQueue;
    private EditText first_name,last_name,mobile,email,requirment,servies,password;
    private String stock_cash="0",energy_crude="0",fo="0",base_metals="0",nifty_futures="0",ncdx_agri="0",mcx_bullion="0",terms_conditions="0";
     String[] array;
    private Button btn_submit;
    private CheckBox cb_stock_cash,cb_energy_crude,cb_fo,cb_basemetals,cb_nifty,cb_ncdex_agri,cb_mcx_bullion,cb_terms;
    String profile;
    public static final String MyPREFERENCES = "MyPrefs" ;
    SharedPreferences sharedpreferences;

Context context =getContext();


    public Free_trialFragment() {

        // Required empty public constructor
    }


    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        //profile_list.add(ge)
        View view=inflater.inflate(R.layout.fragment_free_trial, container, false);
        first_name=view.findViewById(R.id.first_name);
        last_name=view.findViewById(R.id.last_name);
        mobile=view.findViewById(R.id.mobile);
        email=view.findViewById(R.id.email);

        password=view.findViewById(R.id.password);
        requirment=view.findViewById(R.id.requirment);
        btn_submit=view.findViewById(R.id.btn_submit);
        cb_stock_cash=view.findViewById(R.id.cb_stock_cash);
       // cb_stock_cash.setOnClickListener(this);
        cb_energy_crude=view.findViewById(R.id.cb_energy_crude);
        cb_fo=view.findViewById(R.id.cb_fo);
        cb_terms=view.findViewById(R.id.cb_terms);
        cb_basemetals=view.findViewById(R.id.cb_basemetals);
        cb_nifty=view.findViewById(R.id.cb_nifty);
        cb_ncdex_agri=view.findViewById(R.id.cb_ncdex_agri);
        cb_mcx_bullion=view.findViewById(R.id.cb_mcx_bullion);
        final Spinner spinner =  view.findViewById(R.id.profile_spinner);
//     nifty_futures="0",
        ArrayAdapter<CharSequence> adapter = ArrayAdapter.createFromResource(getContext(),
                R.array.profile_list,R.layout.spinner_text);

        spinner.setAdapter(adapter);
       spinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
           @Override
           public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                profile=spinner.getSelectedItem().toString();
               //Toast.makeText(getContext(), "msupplier"+msupplier, Toast.LENGTH_SHORT).show();
           }

           @Override
           public void onNothingSelected(AdapterView<?> parent) {

           }
       });
        cb_stock_cash.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (cb_stock_cash.isChecked()){
                    stock_cash="1";
                }
                else{

                    stock_cash="0";

                }
            }
        });

        cb_energy_crude.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (cb_energy_crude.isChecked()){
                    energy_crude="1";
                }else {
                    energy_crude="0";
                }
            }
        });
        cb_fo.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (cb_fo.isChecked()){
                    fo="1";
                }else{
                    fo="0";
                }
            }
        });

        cb_basemetals.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (cb_basemetals.isChecked()){
                    base_metals="1";
                }else{
                    base_metals="0";
                }
            }
        });
        cb_nifty.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (cb_nifty.isChecked()){
                    nifty_futures="1";
                }else{
                    nifty_futures="0";
                }
            }
        });
        cb_ncdex_agri.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (cb_ncdex_agri.isChecked()){
                    ncdx_agri="1";
                }else {
                    ncdx_agri="0";
                }
            }
        });
        cb_mcx_bullion.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (cb_mcx_bullion.isChecked()){
                    mcx_bullion="1";
                }else {
                    mcx_bullion="0";
                }
            }
        });
        cb_terms.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if(cb_terms.isChecked()){
                    terms_conditions="1";
                    // User_Registration();
                }else{
                    terms_conditions="0";

                }
            }
        });

    mRequestQueue = Volley.newRequestQueue(getContext());
        btn_submit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                array= new String[]{stock_cash, energy_crude, fo, base_metals, nifty_futures, ncdx_agri, mcx_bullion};

                if(TextUtils.equals(first_name.getText().toString(),""))
                {
                    Toast.makeText(getContext(), "Enter First Name", Toast.LENGTH_SHORT).show();
                }
                else if(TextUtils.equals(last_name.getText().toString(),"")){
                    Toast.makeText(getContext(), "Enter Last Name", Toast.LENGTH_SHORT).show();
                }
                else if(TextUtils.equals(mobile.getText().toString(),"")){
                    Toast.makeText(getContext(), "Enter Mobile", Toast.LENGTH_SHORT).show();
                }
                else if(TextUtils.equals(email.getText().toString(),"")){
                    Toast.makeText(getContext(), "Enter Email Id", Toast.LENGTH_SHORT).show();
                }
                else if(TextUtils.equals(password.getText().toString(),"")){
                    Toast.makeText(getContext(), "Enter Password", Toast.LENGTH_SHORT).show();
                }
                else if(TextUtils.equals(profile,"Select Profile")){
                    Toast.makeText(getContext(), "Select Profile", Toast.LENGTH_SHORT).show();
                }
               else if(TextUtils.equals(requirment.getText().toString(),"")){
                    Toast.makeText(getContext(), "Enter Requirment", Toast.LENGTH_SHORT).show();
                }


                else if(TextUtils.equals(terms_conditions,"0")){
                    Toast.makeText(getContext(), "Accept Terms and Conditions", Toast.LENGTH_SHORT).show();

                }
                else {
                      User_Registration();
                     }








            }
        });

        // Inflate the layout for this fragment


        return view;
    }

    private void User_Registration()
    {


        final ProgressDialog dialog = new ProgressDialog(getContext(), ProgressDialog.THEME_HOLO_DARK);
        dialog.setProgressStyle(ProgressDialog.STYLE_SPINNER);
        dialog.setTitle("Please wait");
        dialog.setMessage("Loading registration... ");
        dialog.show();
        StringRequest stringRequest=new StringRequest(Request.Method.POST, Api_Url.REGISTRATION, new Response.Listener<String>() {
            @Override
            public void onResponse(String response) {
                dialog.hide();
                //Toast.makeText(getContext(), "Response"+response, Toast.LENGTH_SHORT).show();
                try{
                    JSONObject jsonObject = new JSONObject(response);
                    String status = jsonObject.getString("status");
                    String msg = jsonObject.getString("msg");

                    if (TextUtils.equals(status, "1")) {
                        SharedPreferences.Editor editor = sharedpreferences.edit();
                        editor.putBoolean("IsLogin",true);
                        //editor.putString("phone",ed_login_phone_no.getText().toString());
                        editor.commit();
                        startActivity(new Intent(getActivity(),HomeActivity.class));

                    }
                }
                catch(Exception ex){
                    dialog.hide();

                }



            }
        }, new Response.ErrorListener() {

            @Override
            public void onErrorResponse(VolleyError error) {
                Toast.makeText(getContext(), "Response"+error, Toast.LENGTH_SHORT).show();
                dialog.hide();
            }
        })
        {

            @Override
            public Map<String, String> getHeaders()throws AuthFailureError {
                Map<String, String> params = new HashMap<String, String>();
                params.put("Authorization", "Basic YWRtaW46MTIzNA==");
                return params;
            }
            @Override
            protected Map<String, String> getParams() {

                Map<String, String> params = new HashMap<String, String>();
                params.put("FirstName", first_name.getText().toString());
                params.put("Lastname", last_name.getText().toString());
                params.put("Email", email.getText().toString());
                params.put("Mobile", mobile.getText().toString());
                params.put("Requirements", requirment.getText().toString());
                params.put("Profile", profile);
                params.put("Services",array.toString());
                params.put("Password",password.getText().toString() );


                return params;
            }
        };
        mRequestQueue.add(stringRequest);

    }

}
