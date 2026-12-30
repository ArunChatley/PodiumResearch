package com.podium.podium.podiumresearch.first_page_activity.forget_password;


import android.app.ProgressDialog;
import android.content.Intent;
import android.os.Bundle;
import android.support.v4.app.Fragment;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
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

import org.json.JSONObject;

import java.util.HashMap;
import java.util.Map;

/**
 * A simple {@link Fragment} subclass.
 */
public class ForgetPasswordFragment extends Fragment {

  private  EditText ed_fg_email;

    RequestQueue mrequestQueue;
    public ForgetPasswordFragment() {
        // Required empty public constructor
    }


    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View view=inflater.inflate(R.layout.fragment_forget_password, container, false);

        ed_fg_email=view.findViewById(R.id.ed_fg_email);
        mrequestQueue = Volley.newRequestQueue(getContext());
        // Inflate the layout for this fragment
        return view;
    }



    public void forgetpassword(){
        final ProgressDialog dialog = new ProgressDialog(getContext(), ProgressDialog.THEME_HOLO_DARK);
        dialog.setProgressStyle(ProgressDialog.STYLE_SPINNER);
        dialog.setTitle("Please wait");
        dialog.setMessage("Loading... ");
        dialog.show();

        StringRequest stringRequest=new StringRequest(Request.Method.POST, Api_Url.LOGIN_URL, new Response.Listener<String>() {
            @Override
            public void onResponse(String response) {
                dialog.hide();

                try{
                    JSONObject jsonObject = new JSONObject(response);
                    String status = jsonObject.getString("status");
                    String msg = jsonObject.getString("msg");
                    Toast.makeText(getContext(), msg, Toast.LENGTH_SHORT).show();
                    if (TextUtils.equals(status, "1")) {
                        startActivity(new Intent(getActivity(),HomeActivity.class));

                    }
                }
                catch(Exception ex){
                    dialog.hide();
//                    Toast.makeText(getContext(), "error Minakshi"+ex, Toast.LENGTH_SHORT).show();
                }
            }
        }, new Response.ErrorListener() {
            @Override
            public void onErrorResponse(VolleyError error) {
                Toast.makeText(getContext(),""+error, Toast.LENGTH_SHORT).show();
            }
        }){

            @Override
            public Map<String, String> getHeaders()throws AuthFailureError {
                Map<String, String> params = new HashMap<String, String>();
                params.put("Authorization", "Basic YWRtaW46MTIzNA==");
                return params;
            }
            @Override
            protected Map<String, String> getParams() {

                Map<String, String> params = new HashMap<String, String>();
                params.put("Email", ed_fg_email.getText().toString());
                return params;
            }
        };
        mrequestQueue.add(stringRequest);
    }


}
