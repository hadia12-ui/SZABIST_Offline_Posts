package com.example.offlinepostsapp.activities;

import android.os.Bundle;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

import com.example.offlinepostsapp.R;
import com.example.offlinepostsapp.utils.PrefManager;

public class BaseActivity extends AppCompatActivity {

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {

        PrefManager pref = new PrefManager(this);

        switch (pref.getTheme()) {
            case "dark":
                setTheme(R.style.Theme_OfflinePostsApp_Dark);
                break;

            case "blue":
                setTheme(R.style.Theme_OfflinePostsApp_Blue);
                break;

            default:
                setTheme(R.style.Theme_OfflinePostsApp_Light);
                break;
        }

        super.onCreate(savedInstanceState);
    }
}
