package com.graphql.demo.service;

import com.graphql.demo.model.Movie;
import com.graphql.demo.observer.QueryEventManager;
import com.graphql.demo.repository.MovieRepository;

import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class MovieService {

    private final MovieRepository movieRepository;
    private final QueryEventManager queryEventManager;

    public MovieService(MovieRepository movieRepository, QueryEventManager queryEventManager) {
        this.movieRepository = movieRepository;
        this.queryEventManager = queryEventManager;
    }

    public List<Movie> findAll() {
        List<Movie> results = movieRepository.findAll();
        queryEventManager.notifyObservers("MOVIES_ALL", "all", results.size());
        return results;
    }

    public Optional<Movie> findById(Long id) {
        Optional<Movie> result = movieRepository.findById(id);
        queryEventManager.notifyObservers("MOVIE_BY_ID", String.valueOf(id), result.isPresent() ? 1 : 0);
        return result;
    }

    public List<Movie> findByGenre(String genre) {
        List<Movie> results = movieRepository.findByGenreIgnoreCase(genre);
        queryEventManager.notifyObservers("MOVIES_BY_GENRE", genre, results.size());
        return results;
    }

    public List<Movie> findByMinRating(Double minRating) {
        List<Movie> results = movieRepository.findByRatingGreaterThanEqual(minRating);
        queryEventManager.notifyObservers("MOVIES_BY_RATING", String.valueOf(minRating), results.size());
        return results;
    }

    public List<Movie> search(String term) {
        List<Movie> results = movieRepository.searchByTerm(term);
        queryEventManager.notifyObservers("MOVIES_SEARCH", term, results.size());
        return results;
    }

    public Movie save(Movie movie) {
        Movie saved = movieRepository.save(movie);
        queryEventManager.notifyObservers("MOVIE_CREATED", saved.getTitle(), 1);
        return saved;
    }

    public List<String> findAllGenres() {
        return movieRepository.findAllGenres();
    }

    public Double findAverageRating() {
        return movieRepository.findAverageRating();
    }

    public long count() {
        return movieRepository.count();
    }
}
