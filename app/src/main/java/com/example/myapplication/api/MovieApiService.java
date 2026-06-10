package com.example.myapplication.api;

import com.example.myapplication.model.Movie;
import java.util.List;
import retrofit2.Call;
import retrofit2.http.GET;

public interface MovieApiService {
    @GET("shows")
    Call<List<Movie>> getMovies();
}
