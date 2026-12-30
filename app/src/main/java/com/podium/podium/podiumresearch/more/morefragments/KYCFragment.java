package com.podium.podium.podiumresearch.more.morefragments;


import android.app.DownloadManager;
import android.app.ProgressDialog;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.provider.MediaStore;
import android.support.v4.app.Fragment;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import com.android.volley.AuthFailureError;
import com.android.volley.NetworkResponse;
import com.android.volley.Request;
import com.android.volley.Response;
import com.android.volley.RetryPolicy;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.Volley;
import com.podium.podium.podiumresearch.EndPoints;
import com.podium.podium.podiumresearch.R;
import com.podium.podium.podiumresearch.UploadImage.CameraMainActivity;
import com.podium.podium.podiumresearch.UploadImage.VolleyMultipartRequest;
import com.podium.podium.podiumresearch.api.Api_Url;

import org.json.JSONObject;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

import static android.app.Activity.RESULT_OK;

/**
 * A simple {@link Fragment} subclass.
 */
public class KYCFragment extends Fragment {
    private DownloadManager downloadManager;
    private Button btn_download, btn_chooseFile,btn_submit;
    public static final int PICK_IMAGE = 1;
    private Bitmap bitmap;
    private TextView txt_file_name;


    public KYCFragment() {
        // Required empty public constructor
    }


    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_kyc, container, false);
        // Inflate the layout for this fragment

        btn_download = view.findViewById(R.id.btn_download);
        btn_chooseFile = view.findViewById(R.id.btn_chooseFile);
        txt_file_name=view.findViewById(R.id.txt_file_name);
        // Image view to show image after downloading
        //my_image = (ImageView) findViewById(R.id.my_image);
        btn_download.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                downloadManager = (DownloadManager) getActivity().getSystemService(getContext().DOWNLOAD_SERVICE);
                Uri uri = Uri.parse("http://www.podiumresearch.in/form/KYC.pdf");
                DownloadManager.Request request = new DownloadManager.Request(uri);
                request.setNotificationVisibility(DownloadManager.Request.VISIBILITY_VISIBLE_NOTIFY_ONLY_COMPLETION);
                Long reference = downloadManager.enqueue(request);

            }
        });
       view.findViewById(R.id.btn_submit).setOnClickListener(new View.OnClickListener() {
    @Override
    public void onClick(View v) {
        uploadBitmap(bitmap);
    }
});
        view.findViewById(R.id.btn_chooseFile).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                //if the tags edittext is empty
                //we will throw input error
//                if (editTextTags.getText().toString().trim().isEmpty()) {
//                    editTextTags.setError("Enter tags first");
//                    editTextTags.requestFocus();
//                    return;
//                }

                //if everything is ok we will open image chooser
                Intent intent = new Intent();
                intent.setType("image/*");
                intent.setAction(Intent.ACTION_PICK);
                startActivityForResult(Intent.createChooser(intent, "Select Picture"), PICK_IMAGE);
//                Intent i = new Intent(Intent.ACTION_PICK, MediaStore.Images.Media.EXTERNAL_CONTENT_URI);
//                startActivityForResult(i, 100);
            }
        });

        return view;
    }

    @Override
    public void onActivityResult(int requestCode, int resultCode, Intent data) {


        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == PICK_IMAGE && resultCode == RESULT_OK && data != null) {

            //getting the image Uri
            Uri imageUri = data.getData();

            Log.i("TAG", "Some exception " + imageUri);
            try {
                bitmap = MediaStore.Images.Media.getBitmap(getContext().getContentResolver(), imageUri);
                txt_file_name.setText(imageUri.toString());

                //imageView.setImageBitmap(bitmap);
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
        final ProgressDialog dialog = new ProgressDialog(getContext(), ProgressDialog.THEME_HOLO_DARK);
        dialog.setProgressStyle(ProgressDialog.STYLE_SPINNER);
        dialog.setTitle("Please wait");
        dialog.setMessage("Loading... ");
        dialog.show();
        //our custom volley request
        VolleyMultipartRequest volleyMultipartRequest = new VolleyMultipartRequest(Request.Method.POST, Api_Url.KYC_URL,
                new Response.Listener<NetworkResponse>() {
                    @Override
                    public void onResponse(NetworkResponse response) {

                        Toast.makeText(getContext(),response.toString(), Toast.LENGTH_SHORT).show();
                       // JSONObject obj = new JSONObject(response);
                        String resultResponse = new String(response.data);
                        dialog.hide();
                        Log.d("TAG","Response Main Volly");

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
                params.put("FirstName", "Ankit");
                params.put("LastName", "kumar");
                params.put("Mobile", "8860229485");
                params.put("Email", "minakshisaini781@gmail.com");
                params.put("KYCDate", "2018-03-12");
                params.put("PANNO", "145sdsd1454545wew");
                params.put("AdharNo", "1452klfjkd1452s");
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
                Toast.makeText(getContext(), "camera error"+error, Toast.LENGTH_SHORT).show();
            }
        });
        Volley.newRequestQueue(getContext()).add(volleyMultipartRequest);
    }

}
