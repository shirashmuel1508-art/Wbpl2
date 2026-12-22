package com.shira.wbpl2;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;

import com.google.android.material.bottomnavigation.BottomNavigationView;

public class MainActivity extends AppCompatActivity {

    BottomNavigationView bottomNavigation;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        bottomNavigation = findViewById(R.id.bottomNavigation);

        // Default screen
        if (savedInstanceState == null) {
            loadFragment(new HomeFragment());
        }

        // Navigation menu
        bottomNavigation.setOnItemSelectedListener(item -> {

            int id = item.getItemId();

            if (id == R.id.nav_home) {
                loadFragment(new HomeFragment());

            } else if (id == R.id.nav_training) {
                loadFragment(new TrainingFragment());

            } else if (id == R.id.nav_goals) {
                loadFragment(new GoalsFragment());

            } else if (id == R.id.nav_stats) {
                loadFragment(new StatsFragment());

            } else if (id == R.id.nav_profile) {
                loadFragment(new ProfileFragment());

            } else {
                return false;
            }

            return true;
        });
    }

    private void loadFragment(Fragment fragment) {

        getSupportFragmentManager()
                .beginTransaction()
                .replace(R.id.fragmentContainer, fragment)
                .commit();
    }
}