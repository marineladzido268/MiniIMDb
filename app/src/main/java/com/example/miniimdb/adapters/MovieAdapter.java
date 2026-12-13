package com.example.miniimdb.adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.miniimdb.R;
import com.example.miniimdb.MovieDetailsActivity;
import com.example.miniimdb.models.Movie;

import java.util.ArrayList;
import android.widget.ImageButton;

import android.content.SharedPreferences;
import java.util.HashSet;
import java.util.Set;

public class MovieAdapter extends
        RecyclerView.Adapter<MovieAdapter.MovieViewHolder>{
    private ArrayList<Movie> movieList;

    private ArrayList<Movie> originalList;

    public MovieAdapter(ArrayList<Movie> movieList){
        this.movieList = new ArrayList<>(movieList);
        this.originalList = new ArrayList<>(movieList);
    }

    // Pretraga filmova
    public void filterMovies(String text) {

        movieList.clear();

        if (text.isEmpty()) {
            movieList.addAll(originalList);
        } else {
            for (Movie movie : originalList) {

                if (movie.getTitle().toLowerCase()
                        .contains(text.toLowerCase())) {

                    movieList.add(movie);
                }
            }
        }

        notifyDataSetChanged();
    }
    public static class MovieViewHolder extends RecyclerView.ViewHolder {

        ImageView moviePoster;
        ImageButton favoriteButton;
        TextView movieTitle, movieGenre, movieRating;
        public MovieViewHolder(@NonNull View itemView) {
            super(itemView);

            moviePoster = itemView.findViewById(R.id.moviePoster);
            movieTitle = itemView.findViewById(R.id.movieTitle);
            movieGenre = itemView.findViewById(R.id.movieGenre);
            movieRating = itemView.findViewById(R.id.movieRating);

            favoriteButton = itemView.findViewById(R.id.favoriteButton);

            itemView.setOnClickListener(v -> {
                int position = getAdapterPosition();

                if (position != RecyclerView.NO_POSITION) {
                    android.content.Intent intent =
                            new android.content.Intent(v.getContext(), MovieDetailsActivity.class);

                    intent.putExtra("movie_position", position);

                    v.getContext().startActivity(intent);
                }
            });
        }
    }
    @NonNull
    @Override
    public MovieViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {

        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_movie, parent, false);

        return new MovieViewHolder(view);
    }
    @Override
    public void onBindViewHolder(@NonNull MovieViewHolder holder, int position) {

        Movie movie = movieList.get(position);

        holder.movieTitle.setText(movie.getTitle());
        holder.movieGenre.setText(movie.getGenre());
        holder.movieRating.setText("★ " + movie.getRating() + " / 10");
        holder.moviePoster.setImageResource(movie.getPoster());

        SharedPreferences preferences = holder.itemView.getContext()
                .getSharedPreferences("MovieFavorites", android.content.Context.MODE_PRIVATE);

        Set<String> favorites = preferences.getStringSet("favorites", new HashSet<>());

        if (favorites.contains(movie.getTitle())) {
            holder.favoriteButton.setImageResource(android.R.drawable.btn_star_big_on);
        } else {
            holder.favoriteButton.setImageResource(android.R.drawable.btn_star_big_off);
        }

        holder.favoriteButton.setOnClickListener(v -> {

            Set<String> updatedFavorites = new HashSet<>(
                    preferences.getStringSet("favorites", new HashSet<>())
            );

            if (updatedFavorites.contains(movie.getTitle())) {
                updatedFavorites.remove(movie.getTitle());
            } else {
                updatedFavorites.add(movie.getTitle());
            }

            preferences.edit()
                    .putStringSet("favorites", updatedFavorites)
                    .apply();

            if (updatedFavorites.contains(movie.getTitle())) {
                holder.favoriteButton.setImageResource(android.R.drawable.btn_star_big_on);
            } else {
                holder.favoriteButton.setImageResource(android.R.drawable.btn_star_big_off);
            }
        });
    }
    @Override
    public int getItemCount() {
        return movieList.size();
    }
}
