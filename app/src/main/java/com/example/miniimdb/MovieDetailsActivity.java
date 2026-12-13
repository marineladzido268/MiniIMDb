package com.example.miniimdb;

import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.example.miniimdb.models.Movie;

import com.example.miniimdb.data.MovieData;
import java.util.ArrayList;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.miniimdb.adapters.ActorAdapter;

import android.widget.RatingBar;

public class MovieDetailsActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_movie_details);

        // Preuzimanje rednog broja odabranog filma
        int position = getIntent().getIntExtra("movie_position", -1);

// Učitavanje liste filmova
        ArrayList<Movie> movieList = MovieData.getMovies();

// Provjera da li film postoji
        if (position == -1 || position >= movieList.size()) {
            finish();
            return;
        }

// Uzimanje odabranog filma
        Movie movie = movieList.get(position);

        // Povezivanje elemenata iz XML-a
        ImageView poster = findViewById(R.id.detailPoster);
        TextView title = findViewById(R.id.detailTitle);
        TextView genre = findViewById(R.id.detailGenre);
        TextView rating = findViewById(R.id.detailRating);
        TextView description = findViewById(R.id.detailDescription);

// Postavljanje podataka o filmu
        poster.setImageResource(movie.getPoster());
        title.setText(movie.getTitle());
        genre.setText(movie.getGenre());
        rating.setText("★ " + movie.getRating() + " / 10");
        description.setText(movie.getDescription());

        // Ocjenjivanje filma
        RatingBar userRatingBar = findViewById(R.id.userRatingBar);
        TextView userRatingText = findViewById(R.id.userRatingText);

// Čuvanje ocjene
        android.content.SharedPreferences preferences =
                getSharedPreferences("MovieRatings", MODE_PRIVATE);

// Učitavanje prethodne ocjene
        float savedRating = preferences.getFloat("rating_" + position, 0);

        userRatingBar.setRating(savedRating);

// Prikaz postojeće ocjene
        if (savedRating > 0) {
            userRatingText.setText("Your rating: " + savedRating + " / 5");
        }

// Reakcija na promjenu ocjene
        userRatingBar.setOnRatingBarChangeListener((bar, ratingValue, fromUser) -> {

            userRatingText.setText("Your rating: " + ratingValue + " / 5");

            preferences.edit()
                    .putFloat("rating_" + position, ratingValue)
                    .apply();
        });

        // Prikaz glumaca
        RecyclerView actorsRecyclerView = findViewById(R.id.actorsRecyclerView);

        LinearLayoutManager layoutManager = new LinearLayoutManager(
                this, LinearLayoutManager.HORIZONTAL, false);

        actorsRecyclerView.setLayoutManager(layoutManager);

        ActorAdapter actorAdapter = new ActorAdapter(movie.getActors());

        actorsRecyclerView.setAdapter(actorAdapter);
    }
}