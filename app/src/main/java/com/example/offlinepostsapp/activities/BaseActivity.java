package com.example.offlinepostsapp.activities;

import android.os.Bundle;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

import com.example.offlinepostsapp.R;
import com.example.offlinepostsapp.utils.PrefManager;

public class BaseActivity extends AppCompatActivity {

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {

        // Apply saved theme BEFORE super.onCreate()
        PrefManager prefManager = new PrefManager(this);
        String selectedTheme = prefManager.getTheme();

        if ("dark".equals(selectedTheme)) {
            setTheme(R.style.Theme_OfflinePostsApp_Dark);

        } else if ("blue".equals(selectedTheme)) {
            setTheme(R.style.Theme_OfflinePostsApp_Blue);

        } else {
            // Default / Light theme
            setTheme(R.style.Theme_OfflinePostsApp);
        }

        super.onCreate(savedInstanceState);
    }
}
