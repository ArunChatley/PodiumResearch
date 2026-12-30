package com.podium.podium.podiumresearch.services.services_page;

import android.content.Intent;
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
import android.widget.Toast;
import com.podium.podium.podiumresearch.R;
import com.podium.podium.podiumresearch.services.services_fragments.BasicFragment;
import com.podium.podium.podiumresearch.services.services_fragments.HNIFragment;
import com.podium.podium.podiumresearch.services.services_fragments.PlatinumFragment;
import com.podium.podium.podiumresearch.services.services_fragments.PremiumFragment;
import com.podium.podium.podiumresearch.services.services_fragments.RedemptionFragment;
import com.podium.podium.podiumresearch.services.services_fragments.RohidiumFragment;

public class ServicesActivity extends AppCompatActivity {

    private Toolbar toolbar;
    private DrawerLayout drawer_layout;
    private NavigationView nav_view;
    private Fragment fragment;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_services);

        toolbar = findViewById(R.id.toolbar_services);
        drawer_layout = findViewById(R.id.drawer_layout);
        nav_view = findViewById(R.id.nav_view);
        setSupportActionBar(toolbar);
        toolbar.setTitle("Premium Services");
        fragment=new PremiumFragment();
        loadFragment(fragment);
        ActionBar actionbar = getSupportActionBar();
        actionbar.setDisplayHomeAsUpEnabled(true);
        actionbar.setHomeAsUpIndicator(R.mipmap.menu_icon);


        drawer_layout.addDrawerListener(
                new DrawerLayout.DrawerListener() {
                    @Override
                    public void onDrawerSlide(View drawerView, float slideOffset) {
                        // Respond when the drawer's position changes
                    }

                    @Override
                    public void onDrawerOpened(View drawerView) {
                        // Respond when the drawer is opened
                    }

                    @Override
                    public void onDrawerClosed(View drawerView) {
                        // Respond when the drawer is closed
                    }

                    @Override
                    public void onDrawerStateChanged(int newState) {
                        // Respond when the drawer motion state changes
                    }
                }
        );


        nav_view.setNavigationItemSelectedListener(
                new NavigationView.OnNavigationItemSelectedListener() {
                    @Override
                    public boolean onNavigationItemSelected(MenuItem menuItem) {

//menuItem.setChecked(true); // it is for when nav drawer item is checked and it shows by changing colour
                        switch (menuItem.getItemId()) {

                            case R.id.nav_premium:
                                toolbar.setTitle("Premium Services");
                                fragment=new PremiumFragment();
                                loadFragment(fragment);
                                drawer_layout.closeDrawers();
                                return true;

                            case R.id.nav_rohidium:
                                toolbar.setTitle("Rohidium Services");
                                fragment=new RohidiumFragment();
                                loadFragment(fragment);
                                drawer_layout.closeDrawers();
                                return true;

                            case R.id.nav_platinum:
                                toolbar.setTitle("Platinum Services");
                                fragment=new PlatinumFragment();
                                loadFragment(fragment);
                                drawer_layout.closeDrawers();
                                return true;

                            case R.id.nav_HNI:
                                toolbar.setTitle("HNI Services");
                                fragment=new HNIFragment();
                                loadFragment(fragment);
                                drawer_layout.closeDrawers();
                                return true;

                            case R.id.nav_redemption:
                                toolbar.setTitle("Rohidium Services");
                                fragment=new RedemptionFragment();
                                loadFragment(fragment);
                                drawer_layout.closeDrawers();
                                return true;

                            case R.id.nav_basic:
                                toolbar.setTitle("Basic Services");
                                fragment=new BasicFragment();
                                loadFragment(fragment);
                                drawer_layout.closeDrawers();
                                return true;
                        }

                        return true;
                    }
                });


    }


    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        switch (item.getItemId()){
            case android.R.id.home:
                drawer_layout.openDrawer(GravityCompat.START);
                return true;
        }
        return super.onOptionsItemSelected(item);
    }


    private void loadFragment(Fragment fragment) {
        // load fragment
        FragmentTransaction transaction = getSupportFragmentManager().beginTransaction();
        transaction.replace(R.id.fragment_layout, fragment);
        transaction.disallowAddToBackStack();
//        transaction.addToBackStack(null);
        transaction.commit();
    }


}
 