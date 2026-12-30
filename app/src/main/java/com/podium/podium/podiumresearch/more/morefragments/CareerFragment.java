package com.podium.podium.podiumresearch.more.morefragments;


import android.app.ProgressDialog;
import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.provider.MediaStore;
import android.support.v4.app.Fragment;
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
import com.android.volley.NetworkResponse;
import com.android.volley.Request;
import com.android.volley.Response;
import com.android.volley.RetryPolicy;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.Volley;
import com.podium.podium.podiumresearch.R;
import com.podium.podium.podiumresearch.UploadImage.VolleyMultipartRequest;
import com.podium.podium.podiumresearch.api.Api_Url;
import com.podium.podium.podiumresearch.my_profile.MyProfileActivity;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

import static android.app.Activity.RESULT_OK;

/**
 * A simple {@link Fragment} subclass.
 */
public class CareerFragment extends Fragment {
    private EditText ed_career_fname,ed_career_email,ed_career_phone,ed_career_address,
            ed_career_qualification,ed_career_exp,ed_career_year,ed_caeer_msg;
    private Button btn_career_submit,btn_career_reset;
    private TextView upload_cv,cv_path;

    public static final int PICK_IMAGE = 1;
    private Bitmap bitmap;
    public CareerFragment() {
        // Required empty public constructor
    }


    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {

        View v=inflater.inflate(R.layout.fragment_career, container, false);
        ed_career_fname=v.findViewById(R.id.ed_career_fname);
        ed_career_email=v.findViewById(R.id.ed_career_email);
        ed_career_phone=v.findViewById(R.id.ed_career_phone);
        ed_career_address=v.findViewById(R.id.ed_career_address);
        ed_career_qualification=v.findViewById(R.id.ed_career_qualification);
        ed_career_exp=v.findViewById(R.id.ed_career_exp);
        ed_career_year=v.findViewById(R.id.ed_career_year);
        ed_caeer_msg=v.findViewById(R.id.ed_caeer_msg);
        btn_career_submit=v.findViewById(R.id.btn_career_submit);
        btn_career_reset=v.findViewById(R.id.btn_career_reset);
        upload_cv=v.findViewById(R.id.upload_cv);
        cv_path=v.findViewById(R.id.cv_path);
        btn_career_submit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if(TextUtils.equals(ed_career_fname.getText().toString(),"")){
                    ed_career_fname.setError("Enter name");
                    //Toast.makeText(getContext(), "Enter name", Toast.LENGTH_SHORT).show();
                }
                else if(TextUtils.equals(ed_career_email.getText().toString(),"")){
                    ed_career_email.setError("Enter email");
                  //  Toast.makeText(getContext(), "Enter email", Toast.LENGTH_SHORT).show();
                }
                else if(TextUtils.equals(ed_career_phone.getText().toString(),"")){
                    ed_career_phone.setError("Enter phone no");
                   //Toast.makeText(getContext(), "Enter phone", Toast.LENGTH_SHORT).show();
                }
                else if(TextUtils.equals(ed_career_address.getText().toString(),"")){
                    ed_career_address.setError("Enter adress");
                    //Toast.makeText(getContext(), "Enter adress", Toast.LENGTH_SHORT).show();
                }
                else if(TextUtils.equals(ed_career_qualification.getText().toString(),"")){
                    ed_career_address.setError("Enter qualification");
                   //  Toast.makeText(getContext(), "Enter qualification", Toast.LENGTH_SHORT).show();
                }
                else if(TextUtils.equals(ed_career_exp.getText().toString(),"")){

                    ed_career_exp.setError("Enter qualification");
                    //Toast.makeText(getContext(), "Enter experience", Toast.LENGTH_SHORT).show();
                }
                else if(TextUtils.equals(ed_career_year.getText().toString(),"")){
                    ed_career_year.setError("Enter year");
                    //Toast.makeText(getContext(), "Enter year", Toast.LENGTH_SHORT).show();
                }
                else if(TextUtils.equals(ed_caeer_msg.getText().toString(),"")){
                    ed_caeer_msg.setError("Enter message");
                   // Toast.makeText(getContext(), "Enter message", Toast.LENGTH_SHORT).show();
                }
                else if(TextUtils.equals(cv_path.getText().toString(),"")){
                    cv_path.setError("Select CV");
                    //Toast.makeText(getContext(), "Select CV", Toast.LENGTH_SHORT).show();
                }
                else{
                      saveCareerDetails(bitmap);
                   }


            }
        });
        btn_career_reset.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                ed_career_fname.setText("");
                ed_career_email.setText("");
                ed_career_phone.setText("");
                ed_career_address.setText("");
                ed_career_qualification.setText("");
                ed_career_exp.setText("");
                ed_career_year.setText("");
                ed_caeer_msg.setText("");
                cv_path.setText("");
            }
        });

        upload_cv.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent();
                intent.setType("image/*");
                intent.setAction(Intent.ACTION_PICK);
                startActivityForResult(Intent.createChooser(intent, "Select Picture"), PICK_IMAGE);
            }
        });

        // Inflate the layout for this fragment
        return v;
    }
    @Override
    public void onActivityResult(int requestCode, int resultCode, Intent data) {


        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == PICK_IMAGE && resultCode == RESULT_OK && data != null) {

            //getting the image Uri
            Uri imageUri = data.getData();
            cv_path.setText(data.getData().toString());


            try {
                bitmap = MediaStore.Images.Media.getBitmap(getContext().getContentResolver(), imageUri);
                //txt_file_name.setText(imageUri.toString());

               // imageView.setImageBitmap(bitmap);
                //uploadBitmap(bitmap);

            } catch (IOException e) {

            }
        }
    }
    public byte[] getFileDataFromDrawable(Bitmap bitmap) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        bitmap.compress(Bitmap.CompressFormat.PNG, 80, byteArrayOutputStream);
        return byteArrayOutputStream.toByteArray();
    }
    private void saveCareerDetails(final Bitmap bitmap) {
        //our custom volley request
        final ProgressDialog dialog = new ProgressDialog(getContext(), ProgressDialog.THEME_HOLO_DARK);
        dialog.setProgressStyle(ProgressDialog.STYLE_SPINNER);
        dialog.setTitle("Please wait");
        dialog.setMessage("Loading... ");
        dialog.show();
        VolleyMultipartRequest volleyMultipartRequest = new VolleyMultipartRequest(Request.Method.POST, Api_Url.Career_URL,
                new Response.Listener<NetworkResponse>() {
                    @Override
                    public void onResponse(NetworkResponse response) {
                        dialog.hide();
                        //Toast.makeText(getContext(),response.toString(), Toast.LENGTH_SHORT).show();
                        // JSONObject obj = new JSONObject(response);
                        String resultResponse = new String(response.data);
                        Log.d("TAG","vollyErrorMina"+resultResponse);
                        //Toast.makeText(getContext(), "Carrer Fragment"+resultResponse, Toast.LENGTH_SHORT).show();

                    }
                },
                new Response.ErrorListener() {
                    @Override
                    public void onErrorResponse(VolleyError error) {
                        dialog.hide();
                        Log.d("TAG","vollyErrorMina"+error.toString());
                        Toast.makeText(getContext(),error.getMessage(), Toast.LENGTH_SHORT).show();
                    }
                }) {

            /*
             * If you want to add more parameters with the image
             * you can do it here
             * here we have only one parameter with the image
             * which is tags
             * */

            @Override
            public Map<String, String> getHeaders()throws AuthFailureError {
                Map<String, String> params = new HashMap<String, String>();
                params.put("Authorization", "Basic YWRtaW46MTIzNA==");
                return params;
            }
            @Override
            protected Map<String, String> getParams() throws AuthFailureError {
                Map<String, String> params = new HashMap<>();

                params.put("FullName",ed_career_fname.getText().toString());
                params.put("Email",ed_career_email.getText().toString());
                params.put("Number",ed_career_phone.getText().toString());
                params.put("Address",ed_career_address.getText().toString());
                params.put("Qualification",ed_career_qualification.getText().toString());
                params.put("Experience",ed_career_exp.getText().toString());
                params.put("Year",ed_career_year.getText().toString());
                params.put("Message",ed_caeer_msg.getText().toString());


                return params;
            }

            /*
             * Here we are passing image by renaming it with a unique name
             * */
            @Override
            protected Map<String, DataPart> getByteData() {
                Map<String, DataPart> params = new HashMap<>();
                long imagename = System.currentTimeMillis();


                params.put("Resume", new DataPart(imagename + ".png", getFileDataFromDrawable(bitmap)));
                return params;
            }
        };

        //adding the request to volley
        volleyMultipartRequest.setRetryPolicy(new RetryPolicy() {
            @Override
            public int getCurrentTimeout() {
                return 50000;
            }

            @Override
            public int getCurrentRetryCount() {
                return 50000;
            }

            @Override
            public void retry(VolleyError error) throws VolleyError {
                Toast.makeText(getContext(), "camera error"+error, Toast.LENGTH_SHORT).show();
            }
        });
        Volley.newRequestQueue(getContext()).add(volleyMultipartRequest);
    }



}
