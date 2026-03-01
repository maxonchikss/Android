package com.example.practice_3_2;

import android.os.Bundle;
import android.view.MenuItem;

import androidx.annotation.NonNull;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;

import com.google.android.material.bottomnavigation.BottomNavigationView;

public class SecondActivity extends AppCompatActivity {

    private ActionBar actionBar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_second);

        actionBar = getSupportActionBar();
        if (actionBar != null) {
            actionBar.setTitle("Главная");
        }

        replaceFragment(new SecondHomeFragment());

        BottomNavigationView bottomNavigationView =
                findViewById(R.id.bottom_navigation);

        bottomNavigationView.setOnNavigationItemSelectedListener(item -> {

            int id = item.getItemId();

            if (id == R.id.home) {
                if (actionBar != null) actionBar.setTitle("Главная");
                replaceFragment(new SecondHomeFragment());
            }
            else if (id == R.id.progress) {
                if (actionBar != null) actionBar.setTitle("Прогресс");
                replaceFragment(new SecondProgressFragment());
            }
            else if (id == R.id.settings) {
                if (actionBar != null) actionBar.setTitle("Настройки");
                replaceFragment(new SecondSettingsFragment());
            }

            return true;
        });
    }

    private void replaceFragment(Fragment fragment) {
        FragmentTransaction transaction = getSupportFragmentManager().beginTransaction();
        transaction.replace(R.id.second_frame, fragment);
        transaction.commit();
    }
}