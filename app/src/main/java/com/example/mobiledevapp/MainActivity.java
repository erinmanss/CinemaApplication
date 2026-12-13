package com.example.mobiledevapp;

import android.os.Bundle;
import android.content.Intent;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.app.ActionBarDrawerToggle;
import androidx.appcompat.widget.Toolbar;
import android.content.SharedPreferences;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.GravityCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.drawerlayout.widget.DrawerLayout;

import com.google.android.material.navigation.NavigationView;


public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        LinearLayout offersCard = findViewById(R.id.offersCard);

        offersCard.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, OffersActivity.class);
            startActivity(intent);
        });


        DrawerLayout drawer = findViewById(R.id.drawerLayout);

        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);

        ActionBarDrawerToggle toggle = new ActionBarDrawerToggle(
                this, drawer, toolbar, R.string.drawer_open, R.string.drawer_close);
        drawer.addDrawerListener(toggle);
        toggle.syncState();
        getSupportActionBar().setDisplayShowTitleEnabled(false);


        NavigationView nav = findViewById(R.id.navigationView);
        nav.setNavigationItemSelectedListener(item -> {
            int id = item.getItemId();
            drawer.closeDrawer(GravityCompat.START);
            if (id == R.id.nav_films) {
                startActivity(new Intent(this, FilmsActivity.class));
            } else if (id == R.id.nav_tickets) {
                startActivity(new Intent(this, TicketsActivity.class));
            } else if (id == R.id.nav_offers) {
                startActivity(new Intent(this, OffersActivity.class));
            } else if (id == R.id.nav_feedback) {
                startActivity(new Intent(this, FeedbackActivity.class));
            } else if (id == R.id.nav_contact) {
                startActivity(new Intent(this, ContactActivity.class));
            } else if (id == R.id.nav_help) {
                startActivity(new Intent(this, HelpActivity.class));
            }
            return true;
        });
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }

    @Override
    protected void onResume(){
        super.onResume();
        SharedPreferences feedbackPrefs = getSharedPreferences("feedback_prefs", MODE_PRIVATE);
        TextView tvLatestFeedback = findViewById(R.id.tvLatestFeedback);
        tvLatestFeedback.setText(feedbackPrefs.getString("latest_feedback", "no feedback yet."));
    }
}


