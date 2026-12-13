package com.example.mobiledevapp;

import android.os.Bundle;

import android.content.Intent;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.ActionBarDrawerToggle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.core.graphics.Insets;
import androidx.core.view.GravityCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.drawerlayout.widget.DrawerLayout;

import android.widget.TextView;
import android.widget.ImageView;

import com.google.android.material.navigation.NavigationView;

public class MovieInfoActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_movie_info);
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
            if (id == R.id.nav_home) {
                Intent intent = new Intent(this, MainActivity.class);
                intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
                startActivity(intent);
            } else if (id == R.id.nav_films) {
                startActivity(new Intent(this, FilmsActivity.class));
            } else if (id == R.id.nav_tickets) {
                startActivity(new Intent(this, TicketsActivity.class));
            }else if (id == R.id.nav_offers) {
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

        String name = getIntent().getStringExtra("MOVIE_NAME");
        String age = getIntent().getStringExtra("MOVIE_AGE");
        String genre = getIntent().getStringExtra("MOVIE_GENRE");
        String runtime = getIntent().getStringExtra("MOVIE_RUNTIME");
        String description = getIntent().getStringExtra("MOVIE_DESCRIPTION");
        int poster = getIntent().getIntExtra("MOVIE_POSTER", 0);

        TextView tvName = findViewById(R.id.tvInfoName);
        TextView tvAge = findViewById(R.id.tvInfoAge);
        TextView tvGenre = findViewById(R.id.tvInfoGenre);
        TextView tvRuntime = findViewById(R.id.tvInfoRuntime);
        TextView tvDescription = findViewById(R.id.tvInfoDescription);
        ImageView imgPoster = findViewById(R.id.imgInfoPoster);


        tvName.setText(name);
        tvAge.setText(age);
        tvGenre.setText(genre);
        tvRuntime.setText(runtime);
        tvDescription.setText(description);
        imgPoster.setImageResource(poster);


        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }
}