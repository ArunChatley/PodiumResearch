package com.podium.podium.podiumresearch.first_page_activity.sign_up;


import android.app.ProgressDialog;
import android.content.Intent;
import android.os.Bundle;
import android.support.v4.app.Fragment;
import android.support.v4.app.FragmentTransaction;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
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
import com.podium.podium.podiumresearch.first_page_activity.FirstPageActivity;
import com.podium.podium.podiumresearch.first_page_activity.log_in.LoginFragment;
import com.podium.podium.podiumresearch.home.HomeActivity;

import org.json.JSONObject;

import java.util.HashMap;
import java.util.Map;

/**
 * A simple {@link Fragment} subclass.
 */
public class SignUpFragment extends Fragment {

private Button btn_submit;
private TextView txt_login;
private EditText ed_signup_email,ed_signup_mobile,ed_signup_password,ed_signup_confirm_password;
RequestQueue mrequestQueue;

    public SignUpFragment() {
        // Required empty public constructor
    }


    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {

        View v=inflater.inflate(R.layout.fragment_sign_up, container, false);
        btn_submit=v.findViewById(R.id.btn_submit);
        txt_login=v.findViewById(R.id.txt_login);
        ed_signup_email=v.findViewById(R.id.ed_signup_email);
        ed_signup_mobile=v.findViewById(R.id.ed_signup_moblie);
        ed_signup_password=v.findViewById(R.id.ed_signup_password);
        ed_signup_confirm_password=v.findViewById(R.id.ed_signup_confirm_password);
        mrequestQueue = Volley.newRequestQueue(getContext());
        btn_submit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(getContext(),HomeActivity.class));
            }
        });
        txt_login.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                final FragmentTransaction ft = getFragmentManager().beginTransaction();
                ft.replace(R.id.contain, new LoginFragment(), "NewFragmentTag");
                ft.addToBackStack(null);
                ft.commit();

            }
        });
        // Inflate the layout for this fragment
        return v;
    }

    public void signup(){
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

                params.put("Email", ed_signup_email.getText().toString());
                params.put("Phone",ed_signup_mobile.getText().toString() );
                params.put("Password",ed_signup_password.getText().toString());
                params.put("ed_signup_confirm_password", ed_signup_confirm_password.getText().toString() );


                return params;
            }
        };
        mrequestQueue.add(stringRequest);
    }


}
