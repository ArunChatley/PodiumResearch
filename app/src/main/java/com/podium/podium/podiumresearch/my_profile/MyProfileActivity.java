package com.podium.podium.podiumresearch.my_profile;

import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.provider.MediaStore;
import android.support.v7.app.AppCompatActivity;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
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

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

public class MyProfileActivity extends AppCompatActivity {
EditText ed_profile_email,ed_profile_current_pack,ed_profile_upgrade_pack,ed_profile_mobile,ed_profile_language;
ImageView imageView;
    public static final int PICK_IMAGE = 1;
    private Bitmap bitmap;
    Button btn_submit;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_my_profile);
        ed_profile_email=findViewById(R.id.ed_profile_email);
        ed_profile_current_pack=findViewById(R.id.ed_profile_current_pack);
        ed_profile_upgrade_pack=findViewById(R.id.ed_profile_upgrade_pack);
        ed_profile_mobile=findViewById(R.id.ed_profile_mobile);
        ed_profile_language=findViewById(R.id.ed_profile_language);
        imageView=findViewById(R.id.imageView);
        btn_submit=findViewById(R.id.btn_submit);
        imageView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent();
                intent.setType("image/*");
                intent.setAction(Intent.ACTION_PICK);
                startActivityForResult(Intent.createChooser(intent, "Select Picture"), PICK_IMAGE);
            }
        });
        btn_submit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                uploadBitmap(bitmap);
            }
        });


    }
    @Override
    public void onActivityResult(int requestCode, int resultCode, Intent data) {


        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == PICK_IMAGE && resultCode == RESULT_OK && data != null) {

            //getting the image Uri
            Uri imageUri = data.getData();

            Log.i("TAG", "Some exception " + imageUri);
            try {
                bitmap = MediaStore.Images.Media.getBitmap(MyProfileActivity.this.getContentResolver(), imageUri);
                //txt_file_name.setText(imageUri.toString());

                imageView.setImageBitmap(bitmap);
                //uploadBitmap(bitmap);

            } catch (IOException e) {
                Log.i("TAG", "Some exception " + e);
            }
        }
    }
    public byte[] getFileDataFromDrawable(Bitmap bitmap) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        bitmap.compress(Bitmap.CompressFormat.PNG, 80, byteArrayOutputStream);
        return byteArrayOutputStream.toByteArray();
    }
    private void uploadBitmap(final Bitmap bitmap) {
        //our custom volley request
        VolleyMultipartRequest volleyMultipartRequest = new VolleyMultipartRequest(Request.Method.POST, Api_Url.KYC_URL,
                new Response.Listener<NetworkResponse>() {
                    @Override
                    public void onResponse(NetworkResponse response) {

                        Toast.makeText(MyProfileActivity.this,response.toString(), Toast.LENGTH_SHORT).show();
                        // JSONObject obj = new JSONObject(response);
                        String resultResponse = new String(response.data);
                        Log.d("TAG","Response Main Volly");

                    }
                },
                new Response.ErrorListener() {
                    @Override
                    public void onErrorResponse(VolleyError error) {

                        Log.d("TAG","vollyErrorMina"+error.toString());
                        Toast.makeText(MyProfileActivity.this,error.getMessage(), Toast.LENGTH_SHORT).show();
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

                params.put("package", ed_profile_current_pack.getText().toString());
                params.put("Mobile", ed_profile_mobile.getText().toString());
                params.put("Email", ed_profile_email.getText().toString());
                params.put("language", ed_profile_language.getText().toString());
                params.put("upgradepackage", ed_profile_upgrade_pack.getText().toString());

                return params;
            }

            /*
             * Here we are passing image by renaming it with a unique name
             * */
            @Override
            protected Map<String, DataPart> getByteData() {
                Map<String, DataPart> params = new HashMap<>();
                long imagename = System.currentTimeMillis();


                params.put("userfile", new DataPart(imagename + ".png", getFileDataFromDrawable(bitmap)));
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
                Toast.makeText(MyProfileActivity.this, "camera error"+error, Toast.LENGTH_SHORT).show();
            }
        });
        Volley.newRequestQueue(MyProfileActivity.this).add(volleyMultipartRequest);
    }


}
