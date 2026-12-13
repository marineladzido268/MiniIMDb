package com.example.miniimdb;

import android.os.Bundle;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.miniimdb.adapters.MovieAdapter;
import com.example.miniimdb.data.MovieData;
import com.example.miniimdb.models.Movie;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;


        });

        // Uzimanje liste filmova
        ArrayList<Movie> movieList = MovieData.getMovies();

        Toast.makeText(this, "Broj filmova: " + movieList.size(), Toast.LENGTH_LONG).show();

        // Povezivanje RecyclerView elementa
        RecyclerView recyclerView = findViewById(R.id.movieRecyclerView);

        // Vertikalni raspored filmova
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        // Povezivanje adaptera
        MovieAdapter adapter = new MovieAdapter(movieList);
        recyclerView.setAdapter(adapter);

        // Funkcija pretrage
        EditText searchInput = findViewById(R.id.searchInput);

        searchInput.addTextChangedListener(new android.text.TextWatcher() {

            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {
            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                adapter.filterMovies(s.toString());
            }

            @Override
            public void afterTextChanged(android.text.Editable s) {
            }
        });
    }
}