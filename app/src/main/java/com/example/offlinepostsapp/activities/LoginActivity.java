package com.example.offlinepostsapp.activities;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.annotation.Nullable;

import com.example.offlinepostsapp.R;
import com.example.offlinepostsapp.utils.PrefManager;

public class LoginActivity extends BaseActivity {

    EditText edtName;
    Button btnLogin;

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        PrefManager pref = new PrefManager(this);

        // Auto redirect if already logged in
        if (pref.isLoggedIn()) {
            startActivity(new Intent(this, MainActivity.class));
            finish();
            return;
        }

        setContentView(R.layout.activity_login);

        edtName = findViewById(R.id.edtName);
        btnLogin = findViewById(R.id.btnLogin);

        btnLogin.setOnClickListener(v -> {
            if (edtName.getText().toString().trim().isEmpty()) {
                Toast.makeText(this, "Please enter name", Toast.LENGTH_SHORT).show();
                return;
            }

            pref.setLoggedIn(true);
            startActivity(new Intent(this, MainActivity.class));
            finish();
        });
    }
}
