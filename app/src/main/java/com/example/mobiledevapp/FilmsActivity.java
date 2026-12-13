package com.example.mobiledevapp;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ListView;
import android.widget.Toast;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Spinner;

import androidx.appcompat.app.ActionBarDrawerToggle;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;
import androidx.activity.EdgeToEdge;
import androidx.appcompat.widget.Toolbar;
import androidx.core.graphics.Insets;
import androidx.core.view.GravityCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.drawerlayout.widget.DrawerLayout;

import com.google.android.material.navigation.NavigationView;

public class FilmsActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_films2);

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
        ListView listFilms = findViewById(R.id.listFilms);
        ArrayList<Movie> allmovies = new ArrayList<>(); //holding all movies
        for (int i = 0; i < 1; i++) {
            allmovies.add(new Movie("Obsession", "18", "Horror", "1hr 50m", "A psychological and supernatural horror film written and directed by Curry Barker. The story follows Bear (Michael Johnston), a socially awkward music shop worker who snaps a mysterious \"One Wish Willow\" trinket so his friend and colleague Nikki (Inde Navarrette) will love him more than anyone else. What starts as a wish-fulfillment fantasy spirals into violent horror, loss of agency, and dark consequences.", R.drawable.obsessionposter));
            allmovies.add(new Movie("The Amazing Spider-Man", "12", "Action", "2hr 16m", "superhero film directed by Marc Webb that reboots the Spider-Man film series, following high school outcast Peter Parker as he gains spider-like powers and confronts the Lizard while uncovering his parents' disappearance.", R.drawable.tasmposter));
            allmovies.add(new Movie("Get Out", "15", "Horror", "1hr 44,", "A psychological horror-thriller written and directed by Jordan Peele, following a Black photographer who visits his white girlfriend's family estate for the weekend and uncovers a sinister secret.",R.drawable.getoutposter));
            allmovies.add(new Movie("Marty Supreme", "15", "Drama", "2hr 29m", "In 1950s New York, ambitious table tennis player Marty Mauser chases money and glory, and will go to almost any length to prove himself on the world stage.", R.drawable.martysupremeposter));
            allmovies.add(new Movie("Whiplash", "15", "Drama", "1hr 46m", "A driven young jazz drummer joins a top music conservatory, where a ruthless instructor pushes him to the edge in pursuit of greatness.", R.drawable.whiplashposter));
            allmovies.add(new Movie("American Psycho", "18", "Horror", "1hr 42m", "Patrick Bateman, a wealthy Manhattan investment banker in the 1980s, hides a violent double life behind a polished, image-obsessed surface.", R.drawable.americanpsycho));
            allmovies.add(new Movie("The Shining", "15", "Horror", "2hr 26m", "Jack Torrance takes a winter caretaker job at the remote Overlook Hotel with his wife and young son. As the snow cuts them off, the hotel's dark influence takes hold of him.", R.drawable.theshining));

        }
        // list for whatever movies are shown on the screen
        ArrayList<Movie> shownMovies = new ArrayList<>();
        movieAdapter adapter = new movieAdapter(this, shownMovies);
        listFilms.setAdapter(adapter);

        // the spinner
        Spinner spinnerGenre = findViewById(R.id.spinnerGenre);
        String[] genres = {"All", "Action", "Drama", "Horror"}; // add more genres if more movies get added
        ArrayAdapter<String> genreAdapter = new ArrayAdapter<>(this,
                android.R.layout.simple_spinner_dropdown_item, genres);
        spinnerGenre.setAdapter(genreAdapter);

        // runs whenever a genre is picked
        spinnerGenre.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                String chosen = genres[position];
                adapter.clear();
                for (Movie m : allmovies) {
                    if (chosen.equals("All") || m.genre.equals(chosen)) {
                        adapter.add(m);
                    }
                }
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) { }
        });

//        listFilms.setOnItemClickListener((parent, view, position, id) -> {
//            Movie selected = adapter.getItem(position);
//            Toast.makeText(this, "Selected: " + selected.title,
//                    Toast.LENGTH_SHORT).show();
//        }); CAANT GET TO WORKKK!!!!


        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }
}