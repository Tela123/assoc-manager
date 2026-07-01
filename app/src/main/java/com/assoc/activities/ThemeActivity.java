package com.assoc.activities;

import android.os.Bundle;
import android.widget.RadioGroup;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.app.AppCompatDelegate;

import com.assoc.R;

public class ThemeActivity extends AppCompatActivity {

    private RadioGroup radioTheme;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_theme);

        radioTheme = findViewById(R.id.radioTheme);

        radioTheme.setOnCheckedChangeListener((group, checkedId) -> {

            if (checkedId == R.id.rbLight) {
                AppCompatDelegate.setDefaultNightMode(
                        AppCompatDelegate.MODE_NIGHT_NO);
            }

            if (checkedId == R.id.rbDark) {
                AppCompatDelegate.setDefaultNightMode(
                        AppCompatDelegate.MODE_NIGHT_YES);
            }

            if (checkedId == R.id.rbSystem) {
                AppCompatDelegate.setDefaultNightMode(
                        AppCompatDelegate.MODE_NIGHT_FOLLOW_SYSTEM);
            }
        });
    }
}