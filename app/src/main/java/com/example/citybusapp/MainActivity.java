package com.example.citybusapp;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Set;

public class MainActivity extends AppCompatActivity {

    ListView listView;
    EditText searchBar;
    ArrayAdapter<String> adapter;
    ArrayList<String> busList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        listView = findViewById(R.id.listView);
        searchBar = findViewById(R.id.searchBar);

        // Bus data
        busList = new ArrayList<>();
        busList.add("101: Majestic → Whitefield (8:00 AM)");
        busList.add("102: Silk Board → KR Puram (9:00 AM)");
        busList.add("103: BTM → Hebbal (10:00 AM)");
        busList.add("104: Indiranagar → Electronic City (11:00 AM)");

        adapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, busList);
        listView.setAdapter(adapter);

        // Search function
        searchBar.addTextChangedListener(new TextWatcher() {
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                adapter.getFilter().filter(s);
            }
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}
            public void afterTextChanged(Editable s) {}
        });

        // Save favorites (max 2)
        listView.setOnItemClickListener((parent, view, position, id) -> {
            String bus = adapter.getItem(position);
            SharedPreferences prefs = getSharedPreferences("CityBusPrefs", MODE_PRIVATE);
            Set<String> favSet = new HashSet<>(prefs.getStringSet("fav_list", new HashSet<>()));

            if (favSet.size() >= 2 && !favSet.contains(bus)) {
                Toast.makeText(this, "You can only add 2 favorites", Toast.LENGTH_SHORT).show();
                return;
            }

            favSet.add(bus);
            prefs.edit().putStringSet("fav_list", favSet).apply();
            Toast.makeText(this, "Saved to Favorites", Toast.LENGTH_SHORT).show();
        });
    }

    // Open favorites screen
    public void openFavorites(View view) {
        startActivity(new Intent(this, FavoritesActivity.class));
    }
}