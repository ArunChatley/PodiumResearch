package com.podium.podium.podiumresearch.first_page_activity;

import android.support.v4.app.FragmentManager;
import android.support.v4.app.FragmentTransaction;
import android.support.v7.app.ActionBar;
import android.support.v7.app.AppCompatActivity;
import android.os.Bundle;
import android.support.v7.widget.Toolbar;

import com.podium.podium.podiumresearch.R;
import com.podium.podium.podiumresearch.first_page_activity.forget_password.ForgetPasswordFragment;
import com.podium.podium.podiumresearch.first_page_activity.log_in.LoginFragment;
import com.podium.podium.podiumresearch.first_page_activity.sign_up.SignUpFragment;
import com.podium.podium.podiumresearch.first_page_activity.trial_log_in.TrialLogInFragment;
import com.podium.podium.podiumresearch.services.services_fragments.HNIFragment;

public class FirstPageActivity extends AppCompatActivity {

    private Toolbar toolbar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_first_page);

        toolbar = findViewById(R.id.toolbar_first_page);
        setSupportActionBar(toolbar);
        getSupportActionBar().setTitle("Podium Research");
        FragmentManager fm=getSupportFragmentManager();

        FragmentTransaction ft=fm.beginTransaction();
        ft.add(R.id.contain,new LoginFragment());
//        fragmentTransaction.disallowAddToBackStack();
        ft.commit();



    }
}
