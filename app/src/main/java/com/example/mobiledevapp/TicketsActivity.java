package com.example.mobiledevapp;

import android.os.Bundle;
import android.content.Intent;
import android.widget.Button;
import android.widget.TextView;
import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.ActionBarDrawerToggle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.SwitchCompat;
import androidx.appcompat.widget.Toolbar;
import androidx.core.graphics.Insets;
import androidx.core.view.GravityCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.drawerlayout.widget.DrawerLayout;

import com.google.android.material.navigation.NavigationView;

public class TicketsActivity extends AppCompatActivity {
    private int adultqty = 0;
    private int childqty = 0;

    private TextView tvAdultQty, tvChildQty, tvBreakdown, tvTotal;
    private SwitchCompat studentSwitch;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_tickets);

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
        tvAdultQty = findViewById(R.id.tvAdultQty);
        tvChildQty = findViewById(R.id.tvChildQty);
        tvBreakdown = findViewById(R.id.tvBreakdown);
        tvTotal = findViewById(R.id.tvTotal);
        studentSwitch = findViewById(R.id.switchStudent);

        Button btnAdultMinus = findViewById(R.id.btnAdultMinus);
        Button btnAdultPlus = findViewById(R.id.btnAdultPlus);
        Button btnChildMinus = findViewById(R.id.btnChildMinus);
        Button btnChildPlus = findViewById(R.id.btnChildPlus);
        Button btnCalc = findViewById(R.id.btnCalculate);
        Button btnClear = findViewById(R.id.btnClear);

        btnAdultMinus.setOnClickListener(v -> {
            if (adultqty > 0) {
                adultqty--;
            }
            showQty();
        });

        btnAdultPlus.setOnClickListener(v -> {
            if (adultqty < 20) {
                adultqty++;
            }
            showQty();
        });

        btnChildMinus.setOnClickListener(v -> {
            if (childqty > 0) {
                childqty--;
            }
            showQty();
        });

        btnChildPlus.setOnClickListener(v -> {
            if (childqty < 20) {
                childqty++;
            }
            showQty();
        });

        btnCalc.setOnClickListener(v -> calculate());
        btnClear.setOnClickListener(v -> clearAll());



        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }


    private void showQty() {
        tvAdultQty.setText(String.valueOf(adultqty));
        tvChildQty.setText(String.valueOf(childqty));
    }

    private void calculate() {
        double adultPrice = 8.50;
        double childPrice = 5.00;

        double adultCost = adultqty * adultPrice;
        double childCost = childqty * childPrice;

        double studentDiscount = 0.00;
        if (studentSwitch.isChecked()) {
            studentDiscount = adultCost * 0.20;
        }

        double total = adultCost + childCost - studentDiscount;


        String breakdown = String.format(
                "Adult x%d: £%.2f\nChild x%d: £%.2f\nStudent discount: -£%.2f",
                adultqty, adultCost, childqty, childCost, studentDiscount);

        tvBreakdown.setText(breakdown);
        tvTotal.setText(String.format("£%.2f", total));
    }

    private void clearAll() {
        adultqty = 0;
        childqty = 0;
        studentSwitch.setChecked(false);
        showQty();
        tvBreakdown.setText("Choose your tickets, then tap Calculate.");
        tvTotal.setText("£0.00");
    }
}





