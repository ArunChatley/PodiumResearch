package com.podium.podium.podiumresearch.pricing;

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
import com.podium.podium.podiumresearch.pricing.pricing_fragments.Basic_PricingFragment;
import com.podium.podium.podiumresearch.pricing.pricing_fragments.premium.Premium_PricingFragment;
import com.podium.podium.podiumresearch.pricing.pricing_fragments.rhodium.Rhodium_Fragment;

public class PricingActivity extends AppCompatActivity {
    private Toolbar toolbar_pricing;
    private DrawerLayout drawer_layout_pricing;
    private NavigationView nav_view_pricing;
    private Fragment fragment;



    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_pricing);
        toolbar_pricing= findViewById(R.id.toolbar_pricing);
        drawer_layout_pricing = findViewById(R.id.drawer_layout_pricing);
        nav_view_pricing = findViewById(R.id.nav_view_pricing);
        setSupportActionBar(toolbar_pricing);

        fragment=new Basic_PricingFragment();
        toolbar_pricing.setTitle("Basic");
        loadFragment(fragment);
        ActionBar actionbar = getSupportActionBar();
        actionbar.setDisplayHomeAsUpEnabled(true);
        actionbar.setHomeAsUpIndicator(R.mipmap.menu_icon);


                drawer_layout_pricing.addDrawerListener(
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
        nav_view_pricing.setNavigationItemSelectedListener(new NavigationView.OnNavigationItemSelectedListener()
        {
            @Override
            public boolean onNavigationItemSelected(MenuItem menuItem) {

                switch (menuItem.getItemId()) {
                    case R.id.nav_basic:
                        toolbar_pricing.setTitle("Basic");
                        fragment=new Basic_PricingFragment();

                        loadFragment(fragment);
                        drawer_layout_pricing.closeDrawers();
                        return true;
                    case R.id.nav_premium_pricing:
                        toolbar_pricing.setTitle("Premium");
                        fragment=new Premium_PricingFragment();
                        loadFragment(fragment);
                        drawer_layout_pricing.closeDrawers();
                        return true;
                    case R.id.nav_rhodium_pricing:
                        toolbar_pricing.setTitle("Rhodium");
                        fragment=new Rhodium_Fragment();
                        loadFragment(fragment);
                        drawer_layout_pricing.closeDrawers();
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
                drawer_layout_pricing.openDrawer(GravityCompat.START);
                return true;
        }
        return super.onOptionsItemSelected(item);
    }

    private void loadFragment(Fragment fragment) {

        FragmentTransaction transaction = getSupportFragmentManager().beginTransaction();
        transaction.replace(R.id.fragment_layout_pricing, fragment);
        transaction.disallowAddToBackStack();
        transaction.commit();
    }
   }
