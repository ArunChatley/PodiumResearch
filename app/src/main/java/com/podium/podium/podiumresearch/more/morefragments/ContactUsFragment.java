package com.podium.podium.podiumresearch.more.morefragments;


import android.content.Intent;
import android.os.Bundle;
import android.support.v4.app.Fragment;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import com.podium.podium.podiumresearch.R;

/**
 * A simple {@link Fragment} subclass.
 */
public class ContactUsFragment extends Fragment {
    private  Button btn_sendMsg;
    private EditText ed_name,ed_email,ed_mobile,ed_subject,ed_msg;

    public ContactUsFragment() {
        // Required empty public constructor
    }


    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {



        // Inflate the layout for this fragment

        View v=inflater.inflate(R.layout.fragment_contact_us, container, false);
        ed_name=v.findViewById(R.id.ed_name);
        ed_email=v.findViewById(R.id.ed_email);
        ed_mobile=v.findViewById(R.id.ed_mobile);
        ed_subject=v.findViewById(R.id.ed_subject);
        ed_msg=v.findViewById(R.id.ed_msg);
        btn_sendMsg=v.findViewById(R.id.btn_sendMsg);

        btn_sendMsg.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                sendMessage();
            }
        });

        return v;
    }

    public void sendMessage(){


        if(TextUtils.equals(ed_name.getText().toString(),"")){

            Toast.makeText(getContext(), "Enter name", Toast.LENGTH_SHORT).show();
        }
        else if(TextUtils.equals(ed_email.getText().toString(),"")){

            Toast.makeText(getContext(), "Enter email", Toast.LENGTH_SHORT).show();
        }
        else if(TextUtils.equals(ed_mobile.getText().toString(),"")){

            Toast.makeText(getContext(), "Enter mobile", Toast.LENGTH_SHORT).show();
        }
        else if(TextUtils.equals(ed_subject.getText().toString(),"")){

            Toast.makeText(getContext(), "Enter subject", Toast.LENGTH_SHORT).show();
        }
        else if(TextUtils.equals(ed_msg.getText().toString(),"")){

            Toast.makeText(getContext(), "Enter Message", Toast.LENGTH_SHORT).show();
        }
        else {
            Intent intent=new Intent(Intent.ACTION_SEND);
            intent.setType("text/plain");
            intent.putExtra(Intent.EXTRA_SUBJECT,ed_subject.getText().toString());
            intent.putExtra(Intent.EXTRA_TEXT,ed_name.getText().toString()+"\n"+ed_mobile.getText()+"\n"+ed_msg.getText().toString());


            startActivity(intent);

        }

    }

}
