package com.example.citybusapp;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

import java.util.Set;

public class FavoritesActivity extends AppCompatActivity {

    TextView favText;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_favorites);

        favText = findViewById(R.id.favText);

        SharedPreferences prefs = getSharedPreferences("CityBusPrefs", MODE_PRIVATE);
        Set<String> favSet = prefs.getStringSet("fav_list", null);

        if (favSet != null && !favSet.isEmpty()) {
            StringBuilder builder = new StringBuilder("Favorites:\n\n");
            for (String bus : favSet) builder.append(bus).append("\n");
            favText.setText(builder.toString());
        } else {
            favText.setText("No Favorites Selected");
        }
    }
}
