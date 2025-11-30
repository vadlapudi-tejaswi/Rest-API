package com.example.demo.service;

import com.example.demo.entity.Movie;
import java.util.List;

public interface MovieService {

    Movie addMovie(Movie movie);

    List<Movie> getAllMovies();

    Movie getMovieById(Integer id);

    Movie updateMovie(Integer id, Movie movie);

    String deleteMovie(Integer id);
}
