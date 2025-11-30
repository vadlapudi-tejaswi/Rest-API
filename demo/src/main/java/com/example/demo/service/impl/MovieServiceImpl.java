package com.example.demo.service.impl;

import com.example.demo.entity.Movie;
import com.example.demo.repository.MovieRepository;
import com.example.demo.service.MovieService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class MovieServiceImpl implements MovieService {

    @Autowired
    private MovieRepository movieRepository;

    @Override
    public Movie addMovie(Movie movie) {
        return movieRepository.save(movie);
    }

    @Override
    public List<Movie> getAllMovies() {
        return movieRepository.findAll();
    }

    @Override
    public Movie getMovieById(Integer id) {
        return movieRepository.findById(id).orElse(null);
    }

    @Override
    public Movie updateMovie(Integer id, Movie movie) {
        Movie existing = movieRepository.findById(id).orElse(null);
        if (existing != null) {
            existing.setTitle(movie.getTitle());
            existing.setLanguage(movie.getLanguage());
            existing.setGenre(movie.getGenre());
            return movieRepository.save(existing);
        }
        return null;
    }

    @Override
    public String deleteMovie(Integer id) {
        movieRepository.deleteById(id);
        return "Movie deleted successfully";
    }
}
