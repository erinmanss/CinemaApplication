package com.example.mobiledevapp;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import android.content.SharedPreferences;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.ActionBarDrawerToggle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.Insets;
import androidx.core.view.GravityCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.drawerlayout.widget.DrawerLayout;

import com.google.android.material.navigation.NavigationView;

public class FeedbackActivity extends AppCompatActivity {


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_feedback);

        SharedPreferences feedbackPrefs = getSharedPreferences("feedback_prefs", MODE_PRIVATE);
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

        EditText etFeedback = findViewById(R.id.etFeedback);
        Button btnSubmitFeedback = findViewById(R.id.btnSubmitFeedback);
        LinearLayout feedbackContainer = findViewById(R.id.feedbackContainer);
        TextView tvEmpty = findViewById(R.id.tvEmpty);



        btnSubmitFeedback.setOnClickListener(v -> {
            String feedback = etFeedback.getText().toString().trim();

            if(feedback.isEmpty()){
                etFeedback.setError("Please Enter Your Feedback!");
                return;
            }

            feedbackPrefs.edit().putString("latest_feedback", feedback).apply();

            View card = getLayoutInflater().inflate(R.layout.item_feedback, feedbackContainer, false);

            TextView tvText = card.findViewById(R.id.tvFeedbackText);

            tvText.setText(feedback);


            tvEmpty.setVisibility(View.GONE);
            feedbackContainer.addView(card, 0);


            etFeedback.setText("");

            Toast.makeText(this,"submitted",Toast.LENGTH_SHORT).show();
        });

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });


    }
}