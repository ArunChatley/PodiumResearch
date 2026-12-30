package com.podium.podium.podiumresearch.more;

import android.support.design.widget.NavigationView;
import android.support.v4.app.Fragment;
import android.support.v4.app.FragmentTransaction;
import android.support.v4.view.GravityCompat;
import android.support.v4.widget.DrawerLayout;
import android.support.v7.app.ActionBar;
import android.support.v7.app.AppCompatActivity;
import android.os.Bundle;
import android.support.v7.widget.Toolbar;
import android.view.MenuItem;
import android.view.View;

import com.podium.podium.podiumresearch.R;
import com.podium.podium.podiumresearch.more.morefragments.CareerFragment;
import com.podium.podium.podiumresearch.more.morefragments.ContactUsFragment;
import com.podium.podium.podiumresearch.more.morefragments.KYCFragment;
import com.podium.podium.podiumresearch.more.morefragments.PaymentFragment;
import com.podium.podium.podiumresearch.more.morefragments.RiskProfilingFragment;

public class MoreActivity extends AppCompatActivity {
    private Toolbar toolbar_more;
    private DrawerLayout drawer_layout_more;
    private NavigationView nav_view_more;
    private Fragment fragment;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_more);
        toolbar_more= findViewById(R.id.toolbar_more);
        drawer_layout_more = findViewById(R.id.drawer_layout_more);
        nav_view_more = findViewById(R.id.nav_view_more);
        setSupportActionBar(toolbar_more);
        toolbar_more.setTitle("Career");
        fragment=new CareerFragment();
        loadFragment(fragment);
        ActionBar actionbar = getSupportActionBar();
        actionbar.setDisplayHomeAsUpEnabled(true);
        actionbar.setHomeAsUpIndicator(R.mipmap.menu_icon);

        drawer_layout_more.addDrawerListener(
                new DrawerLayout.DrawerListener() {
                    @Override
                    public void onDrawerSlide(View view, float v) {

                    }

                    @Override
                    public void onDrawerOpened( View view) {

                    }

                    @Override
                    public void onDrawerClosed( View view) {

                    }

                    @Override
                    public void onDrawerStateChanged(int i) {

                    }
                });
        nav_view_more.setNavigationItemSelectedListener(new NavigationView.OnNavigationItemSelectedListener()
        {
            @Override
            public boolean onNavigationItemSelected(MenuItem menuItem) {

                switch (menuItem.getItemId()) {
                    case R.id.nav_career:
                        toolbar_more.setTitle("Career");
                        fragment=new CareerFragment();

                        loadFragment(fragment);
                        drawer_layout_more.closeDrawers();
                        return true;
                    case R.id.nav_contactus:
                        toolbar_more.setTitle("Contact US");
                        fragment=new ContactUsFragment();
                        loadFragment(fragment);
                        drawer_layout_more.closeDrawers();
                        return true;
                    case R.id.nav_kyc:
                        toolbar_more.setTitle("KYC");
                        fragment=new KYCFragment();
                        loadFragment(fragment);
                        drawer_layout_more.closeDrawers();
                        return true;
                    case R.id.nav_payment:
                        toolbar_more.setTitle("Payment");
                        fragment=new PaymentFragment();
                        loadFragment(fragment);
                        drawer_layout_more.closeDrawers();
                        return true;
                    case R.id.nav_risk_profiling:
                        toolbar_more.setTitle("Risk Profiling");
                        fragment=new RiskProfilingFragment();
                        loadFragment(fragment);
                        drawer_layout_more.closeDrawers();
                        return true;

                }
                return true;
            }
        });


    }
    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        switch (item.getItemId()) {
            case android.R.id.home:
                drawer_layout_more.openDrawer(GravityCompat.START);
                return true;
        }
        return super.onOptionsItemSelected(item);
    }

    private void loadFragment(Fragment fragment) {

        FragmentTransaction transaction = getSupportFragmentManager().beginTransaction();
        transaction.replace(R.id.fragment_layout_more, fragment);
        transaction.disallowAddToBackStack();
        transaction.commit();
    }
}
