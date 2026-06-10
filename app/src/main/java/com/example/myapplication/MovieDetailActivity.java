package com.example.myapplication;

import android.os.Bundle;
import android.text.Html;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.bumptech.glide.Glide;
import com.example.myapplication.api.FavoriteManager;
import com.example.myapplication.databinding.ActivityMovieDetailBinding;
import com.example.myapplication.model.Movie;

public class MovieDetailActivity extends AppCompatActivity {

    private ActivityMovieDetailBinding binding;
    private FavoriteManager favoriteManager;
    private boolean isFav;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityMovieDetailBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());
        
        favoriteManager = new FavoriteManager(this);

        // GERİ TUŞU - EN KESİN YÖNTEM
        binding.toolbarDetail.setTitle("Film Detayı");
        binding.toolbarDetail.setNavigationIcon(androidx.appcompat.R.drawable.abc_ic_ab_back_material);
        binding.toolbarDetail.setNavigationOnClickListener(v -> finish());

        Movie movie = (Movie) getIntent().getSerializableExtra("movie");

        if (movie != null) {
            binding.detailTitle.setText(movie.getTitle());
            binding.detailYear.setText("Yıl: " + movie.getYear());
            binding.detailRating.setText("Puan: " + movie.getRating());
            
            if (movie.getDescription() != null) {
                binding.detailDescription.setText(Html.fromHtml(movie.getDescription(), Html.FROM_HTML_MODE_COMPACT));
            }

            Glide.with(this)
                    .load(movie.getLargePoster())
                    .placeholder(R.mipmap.ic_launcher)
                    .into(binding.detailPoster);

            updateFavoriteUI(movie.getId());

            binding.fabFavorite.setOnClickListener(v -> {
                if (isFav) {
                    favoriteManager.removeFavorite(movie.getId());
                    Toast.makeText(this, "Favorilerden çıkarıldı", Toast.LENGTH_SHORT).show();
                } else {
                    favoriteManager.addFavorite(movie);
                    Toast.makeText(this, "Favorilere eklendi", Toast.LENGTH_SHORT).show();
                }
                updateFavoriteUI(movie.getId());
            });
        }
    }

    private void updateFavoriteUI(int movieId) {
        isFav = favoriteManager.isFavorite(movieId);
        if (isFav) {
            binding.fabFavorite.setImageResource(android.R.drawable.btn_star_big_on);
        } else {
            binding.fabFavorite.setImageResource(android.R.drawable.btn_star_big_off);
        }
    }
}
