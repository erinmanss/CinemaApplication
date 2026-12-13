package com.example.mobiledevapp;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.ArrayList;
import android.content.Intent;
import android.widget.Button;

public class movieAdapter extends ArrayAdapter<Movie> {

    public movieAdapter(Context context, ArrayList<Movie> movies) {
        super(context, 0, movies);
    }

    @NonNull @Override
    public View getView(int position, @Nullable View convertView,
                        @NonNull ViewGroup parent) {
        View row = convertView;
        if (row == null) {
            row = LayoutInflater.from(getContext())
                    .inflate(R.layout.movieitem, parent, false);
        }
        Movie movie = getItem(position);
        ImageView image = row.findViewById(R.id.imgPoster);
        TextView title = row.findViewById(R.id.tvMovieName);
        TextView age = row.findViewById(R.id.tvMovieAge);
        TextView genre = row.findViewById(R.id.tvMovieGenre);
        Button btnInfo = row.findViewById(R.id.btnInfo);
        Button btnTickets = row.findViewById(R.id.btnTickets);
        TextView runtime = row.findViewById(R.id.tvMovieRuntime);
        if (movie != null) {
            image.setImageResource(movie.posterID);
            title.setText(movie.title);
            age.setText(movie.age);
            genre.setText(movie.genre);
            runtime.setText(movie.runtime);

            btnInfo.setOnClickListener(v -> {

                Intent intent = new Intent(getContext(),
                        MovieInfoActivity.class);

                intent.putExtra("MOVIE_NAME", movie.title);
                intent.putExtra("MOVIE_AGE", movie.age);
                intent.putExtra("MOVIE_GENRE", movie.genre);
                intent.putExtra("MOVIE_POSTER", movie.posterID);
                intent.putExtra("MOVIE_RUNTIME", movie.runtime);
                intent.putExtra("MOVIE_DESCRIPTION", movie.description);

                getContext().startActivity(intent);
            });

            btnTickets.setOnClickListener(view -> {
                Intent intent = new Intent(getContext(), TicketsActivity.class);
                getContext().startActivity(intent);
            });
        }
        return row;
    }
}

