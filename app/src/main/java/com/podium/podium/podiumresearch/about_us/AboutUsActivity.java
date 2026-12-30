package com.podium.podium.podiumresearch.about_us;

import android.support.annotation.NonNull;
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
import com.podium.podium.podiumresearch.about_us.aboutus_fragments.AboutFragment;
import com.podium.podium.podiumresearch.about_us.aboutus_fragments.CSRFragment;
import com.podium.podium.podiumresearch.about_us.aboutus_fragments.ProfileFragment;

public class AboutUsActivity extends AppCompatActivity {
    private Toolbar toolbar_about_us;
    private DrawerLayout drawer_layout_about_us;
    private NavigationView nav_view_about_us;
    private Fragment fragment;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_about_us);
        toolbar_about_us= findViewById(R.id.toolbar_about_us);
        drawer_layout_about_us = findViewById(R.id.drawer_layout_about_us);
        nav_view_about_us = findViewById(R.id.nav_view_about_us);
        setSupportActionBar(toolbar_about_us);
        ActionBar actionbar = getSupportActionBar();
        actionbar.setDisplayHomeAsUpEnabled(true);
        actionbar.setHomeAsUpIndicator(R.mipmap.menu_icon);
        fragment=new ProfileFragment();
        loadFragment(fragment);
        drawer_layout_about_us.addDrawerListener(
                new DrawerLayout.DrawerListener() {
            @Override
            public void onDrawerSlide( View view, float v) {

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
        nav_view_about_us.setNavigationItemSelectedListener(new NavigationView.OnNavigationItemSelectedListener()
        {
            @Override
            public boolean onNavigationItemSelected(MenuItem menuItem) {

                switch (menuItem.getItemId()) {
                    case R.id.nav_profile:
                        toolbar_about_us.setTitle("Profile");
                        fragment=new ProfileFragment();
                        loadFragment(fragment);
                        drawer_layout_about_us.closeDrawers();
                        return true;
                    case R.id.nav_about:
                        toolbar_about_us.setTitle("About");
                        fragment=new AboutFragment();
                        loadFragment(fragment);
                        drawer_layout_about_us.closeDrawers();
                        return true;
                    case R.id.nav_crs:
                        toolbar_about_us.setTitle("CRS");
                        fragment=new CSRFragment();
                        loadFragment(fragment);
                        drawer_layout_about_us.closeDrawers();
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
                drawer_layout_about_us.openDrawer(GravityCompat.START);
                return true;
        }
        return super.onOptionsItemSelected(item);
    }

    private void loadFragment(Fragment fragment) {

        FragmentTransaction transaction = getSupportFragmentManager().beginTransaction();
        transaction.replace(R.id.fragment_layout_about_us, fragment);
        transaction.disallowAddToBackStack();
        transaction.commit();
    }
}
