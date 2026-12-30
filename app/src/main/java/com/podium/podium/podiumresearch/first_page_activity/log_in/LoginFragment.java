package com.podium.podium.podiumresearch.first_page_activity.log_in;


import android.app.ProgressDialog;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.support.v4.app.Fragment;
import android.support.v4.app.FragmentTransaction;
import android.text.TextUtils;
import android.util.Log;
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
import com.podium.podium.podiumresearch.first_page_activity.forget_password.ForgetPasswordFragment;
import com.podium.podium.podiumresearch.first_page_activity.free_trial.Free_trialFragment;
import com.podium.podium.podiumresearch.first_page_activity.sign_up.SignUpFragment;
import com.podium.podium.podiumresearch.home.HomeActivity;

import org.json.JSONObject;

import java.util.HashMap;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * A simple {@link Fragment} subclass.
 */
public class LoginFragment extends Fragment {
private TextView txt_forgetpassword,txt_signup;
private Button button_freeTrial,btn_log_submit;
private EditText ed_log_email,ed_log_password;
    public static final String MyPREFERENCES = "MyPrefs" ;
    SharedPreferences sharedpreferences;
RequestQueue mrequestQueue;

    public LoginFragment() {
        // Required empty public constructor
    }


    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        View view=inflater.inflate(R.layout.fragment_login, container, false);
        txt_forgetpassword=view.findViewById(R.id.txt_forgetpassword);
//        txt_signup=view.findViewById(R.id.txt_signup);
        button_freeTrial=view.findViewById(R.id.button_freeTrial);
        btn_log_submit=view.findViewById(R.id.btn_log_submit);
        ed_log_email=view.findViewById(R.id.ed_login_email);
        ed_log_password=view.findViewById(R.id.ed_login_password);
        mrequestQueue = Volley.newRequestQueue(getContext());
        sharedpreferences = getContext().getSharedPreferences(MyPREFERENCES, Context.MODE_PRIVATE);
        btn_log_submit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if(TextUtils.equals(ed_log_email.getText().toString(),""))
                {
                    ed_log_email.setError("Enter Email");
                }
//                else if(isValidEmail(ed_log_email.getText().toString())){
//                    ed_log_email.setError("Enter Valid Email");
//                }
                else if(TextUtils.equals(ed_log_password.getText().toString(),""))
                {
                    ed_log_password.setError("Enter Password");
                }
                else{
                    login();
                }

            }
        });
        txt_forgetpassword.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                final FragmentTransaction ft = getFragmentManager().beginTransaction();
                ft.replace(R.id.contain, new ForgetPasswordFragment());

                ft.commit();
            }
        });
        button_freeTrial.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                final FragmentTransaction ft = getFragmentManager().beginTransaction();
                ft.replace(R.id.contain, new Free_trialFragment());
                ft.commit();
            }
        });
//        txt_signup.setOnClickListener(new View.OnClickListener() {
//            @Override
//            public void onClick(View v) {
//                final FragmentTransaction ft = getFragmentManager().beginTransaction();
//                ft.replace(R.id.contain, new SignUpFragment());
//                ft.commit();
//            }
//        });
        return view;
    }


    public void login(){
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
                        SharedPreferences.Editor editor = sharedpreferences.edit();
                        editor.putBoolean("IsLogin",true);

                        //Toast.makeText(getContext(), "boolean"+sharedpreferences.getBoolean("IsLogin",false), Toast.LENGTH_SHORT).show();


                        //editor.putString("phone",ed_login_phone_no.getText().toString());
                        editor.commit();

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
                dialog.hide();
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

                params.put("Email", ed_log_email.getText().toString());

                params.put("Password",ed_log_password.getText().toString() );


                return params;
            }
        };
        mrequestQueue.add(stringRequest);
 }


   public boolean isValidEmail(String email) {
        Log.d("TAG","isValidM"+email);

        String expression = "^[\\w\\.-]+@([\\w\\-]+\\.)+[A-Z]{2,4}$";
        Pattern pattern = Pattern.compile(expression, Pattern.CASE_INSENSITIVE);
        Matcher matcher = pattern.matcher(email);
        return matcher.matches();
    }

}
