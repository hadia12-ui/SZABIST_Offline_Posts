package com.example.offlinepostsapp.activities;

import android.content.Intent;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import android.widget.Toast;

import androidx.annotation.Nullable;

import com.example.offlinepostsapp.R;
import com.example.offlinepostsapp.database.DatabaseHelper;
import com.example.offlinepostsapp.models.Post;
import com.example.offlinepostsapp.network.ApiService;
import com.example.offlinepostsapp.network.RetrofitClient;
import com.example.offlinepostsapp.utils.PrefManager;

import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class MainActivity extends BaseActivity {

    DatabaseHelper dbHelper;
    ListView listView;

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        dbHelper = new DatabaseHelper(this);
        listView = findViewById(R.id.listViewPosts);

        if (isNetworkAvailable()) {
            fetchPosts();
        } else {
            loadOffline();
        }
    }

    private boolean isNetworkAvailable() {
        ConnectivityManager cm =
                (ConnectivityManager) getSystemService(CONNECTIVITY_SERVICE);
        NetworkInfo net = cm.getActiveNetworkInfo();
        return net != null && net.isConnected();
    }

    private void fetchPosts() {

        ApiService api = RetrofitClient.getClient().create(ApiService.class);

        api.getPosts().enqueue(new Callback<List<Post>>() {
            @Override
            public void onResponse(Call<List<Post>> call, Response<List<Post>> response) {

                if (response.isSuccessful() && response.body() != null) {

                    dbHelper.deleteAllPosts();

                    for (Post p : response.body()) {
                        dbHelper.insertPost(p.getId(), p.getTitle(), p.getBody());
                    }

                    Toast.makeText(MainActivity.this,
                            "Data saved locally",
                            Toast.LENGTH_SHORT).show();

                    loadOffline();
                }
            }

            @Override
            public void onFailure(Call<List<Post>> call, Throwable t) {
                loadOffline();
            }
        });
    }

    private void loadOffline() {

        List<String> posts = dbHelper.getAllPosts();

        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_list_item_1,
                posts
        );

        listView.setAdapter(adapter);
    }

    // ---------- MENU ----------
    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu_main, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {

        PrefManager pref = new PrefManager(this);

        if (item.getItemId() == R.id.menu_light) {
            pref.setTheme("light");
            recreate();
            return true;

        } else if (item.getItemId() == R.id.menu_dark) {
            pref.setTheme("dark");
            recreate();
            return true;

        } else if (item.getItemId() == R.id.menu_blue) {
            pref.setTheme("blue");
            recreate();
            return true;

        } else if (item.getItemId() == R.id.menu_logout) {
            pref.setLoggedIn(false);
            startActivity(new Intent(this, LoginActivity.class));
            finish();
            return true;
        }

        return super.onOptionsItemSelected(item);
    }
}
