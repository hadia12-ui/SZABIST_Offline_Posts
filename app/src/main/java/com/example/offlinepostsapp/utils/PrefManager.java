package com.example.offlinepostsapp.utils;

import android.content.Context;
import android.content.SharedPreferences;

public class PrefManager {

    private static final String PREF_NAME = "app_prefs";
    private static final String KEY_THEME = "theme";
    private static final String KEY_LOGIN = "isLoggedIn";

    SharedPreferences pref;
    SharedPreferences.Editor editor;

    public PrefManager(Context context) {
        pref = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);
        editor = pref.edit();
    }

    // ---------- THEME ----------
    public void setTheme(String theme) {
        editor.putString(KEY_THEME, theme);
        editor.apply();
    }

    public String getTheme() {
        return pref.getString(KEY_THEME, "light");
    }

    // ---------- LOGIN ----------
    public void setLoggedIn(boolean value) {
        editor.putBoolean(KEY_LOGIN, value);
        editor.apply();
    }

    public boolean isLoggedIn() {
        return pref.getBoolean(KEY_LOGIN, false);
    }
}
