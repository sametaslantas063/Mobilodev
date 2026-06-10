package com.example.myapplication;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.example.myapplication.adapter.MovieAdapter;
import com.example.myapplication.api.FavoriteManager;
import com.example.myapplication.databinding.ActivityAboutBinding;
import com.example.myapplication.model.Movie;
import java.util.List;

public class AboutActivity extends AppCompatActivity {
    private ActivityAboutBinding binding;
    private FavoriteManager favoriteManager;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityAboutBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        favoriteManager = new FavoriteManager(this);

        // GERİ TUŞU - EN KESİN YÖNTEM
        binding.toolbarAbout.setTitle("Favoriler");
        binding.toolbarAbout.setNavigationIcon(androidx.appcompat.R.drawable.abc_ic_ab_back_material);
        binding.toolbarAbout.setNavigationOnClickListener(v -> finish());

        setupRecyclerView();
    }

    @Override
    protected void onResume() {
        super.onResume();
        loadFavorites();
    }

    private void setupRecyclerView() {
        binding.recyclerViewFavorites.setLayoutManager(new LinearLayoutManager(this));
    }

    private void loadFavorites() {
        List<Movie> favorites = favoriteManager.getFavorites();
        
        if (favorites.isEmpty()) {
            binding.emptyView.setVisibility(View.VISIBLE);
            binding.recyclerViewFavorites.setVisibility(View.GONE);
        } else {
            binding.emptyView.setVisibility(View.GONE);
            binding.recyclerViewFavorites.setVisibility(View.VISIBLE);
            
            // Çöp kutusu (Silme) dinleyicisi ile adapter kur
            MovieAdapter adapter = new MovieAdapter(favorites, 
                movie -> { // Tıklama
                    Intent intent = new Intent(AboutActivity.this, MovieDetailActivity.class);
                    intent.putExtra("movie", movie);
                    startActivity(intent);
                }, 
                movie -> { // Silme (Çöp Kutusu)
                    favoriteManager.removeFavorite(movie.getId());
                    loadFavorites(); // Listeyi yenile
                }
            );
            binding.recyclerViewFavorites.setAdapter(adapter);
        }
    }
}
