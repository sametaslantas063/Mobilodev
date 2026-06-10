package com.example.myapplication.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.Glide;
import com.example.myapplication.databinding.ItemMovieBinding;
import com.example.myapplication.model.Movie;
import java.util.List;

public class MovieAdapter extends RecyclerView.Adapter<MovieAdapter.MovieViewHolder> {

    private List<Movie> movies;
    private OnItemClickListener listener;
    private OnDeleteClickListener deleteListener;

    public interface OnItemClickListener {
        void onItemClick(Movie movie);
    }

    public interface OnDeleteClickListener {
        void onDeleteClick(Movie movie);
    }

    public MovieAdapter(List<Movie> movies, OnItemClickListener listener) {
        this.movies = movies;
        this.listener = listener;
    }

    public MovieAdapter(List<Movie> movies, OnItemClickListener listener, OnDeleteClickListener deleteListener) {
        this.movies = movies;
        this.listener = listener;
        this.deleteListener = deleteListener;
    }

    @NonNull
    @Override
    public MovieViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        ItemMovieBinding binding = ItemMovieBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
        return new MovieViewHolder(binding);
    }

    @Override
    public void onBindViewHolder(@NonNull MovieViewHolder holder, int position) {
        Movie movie = movies.get(position);
        holder.bind(movie, listener, deleteListener);
    }

    @Override
    public int getItemCount() {
        return movies.size();
    }

    static class MovieViewHolder extends RecyclerView.ViewHolder {
        private ItemMovieBinding binding;

        public MovieViewHolder(ItemMovieBinding binding) {
            super(binding.getRoot());
            this.binding = binding;
        }

        public void bind(Movie movie, OnItemClickListener listener, OnDeleteClickListener deleteListener) {
            binding.movieTitle.setText(movie.getTitle());
            binding.movieYear.setText(String.valueOf(movie.getYear()));
            binding.movieRating.setText("Puan: " + movie.getRating());

            Glide.with(itemView.getContext())
                    .load(movie.getPoster())
                    .into(binding.moviePoster);

            itemView.setOnClickListener(v -> listener.onItemClick(movie));

            if (deleteListener != null) {
                binding.btnDelete.setVisibility(View.VISIBLE);
                binding.btnDelete.setOnClickListener(v -> deleteListener.onDeleteClick(movie));
            } else {
                binding.btnDelete.setVisibility(View.GONE);
            }
        }
    }
}
