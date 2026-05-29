package com.graphql.demo.model;

import java.util.List;

public class CatalogStats {
    private Integer totalMovies;
    private Integer totalBooks;
    private Double averageMovieRating;
    private Double averageBookRating;
    private List<String> genres;

    public CatalogStats() {
    }

    public CatalogStats(Integer totalMovies, Integer totalBooks, Double averageMovieRating, Double averageBookRating,
            List<String> genres) {
        this.totalMovies = totalMovies;
        this.totalBooks = totalBooks;
        this.averageMovieRating = averageMovieRating;
        this.averageBookRating = averageBookRating;
        this.genres = genres;
    }

    public Integer getTotalMovies() {
        return totalMovies;
    }

    public void setTotalMovies(Integer totalMovies) {
        this.totalMovies = totalMovies;
    }

    public Integer getTotalBooks() {
        return totalBooks;
    }

    public void setTotalBooks(Integer totalBooks) {
        this.totalBooks = totalBooks;
    }

    public Double getAverageMovieRating() {
        return averageMovieRating;
    }

    public void setAverageMovieRating(Double averageMovieRating) {
        this.averageMovieRating = averageMovieRating;
    }

    public Double getAverageBookRating() {
        return averageBookRating;
    }

    public void setAverageBookRating(Double averageBookRating) {
        this.averageBookRating = averageBookRating;
    }

    public List<String> getGenres() {
        return genres;
    }

    public void setGenres(List<String> genres) {
        this.genres = genres;
    }

    public static CatalogStatsBuilder builder() {
        return new CatalogStatsBuilder();
    }

    public static class CatalogStatsBuilder {
        private Integer totalMovies;
        private Integer totalBooks;
        private Double averageMovieRating;
        private Double averageBookRating;
        private List<String> genres;

        public CatalogStatsBuilder totalMovies(Integer totalMovies) {
            this.totalMovies = totalMovies;
            return this;
        }

        public CatalogStatsBuilder totalBooks(Integer totalBooks) {
            this.totalBooks = totalBooks;
            return this;
        }

        public CatalogStatsBuilder averageMovieRating(Double averageMovieRating) {
            this.averageMovieRating = averageMovieRating;
            return this;
        }

        public CatalogStatsBuilder averageBookRating(Double averageBookRating) {
            this.averageBookRating = averageBookRating;
            return this;
        }

        public CatalogStatsBuilder genres(List<String> genres) {
            this.genres = genres;
            return this;
        }

        public CatalogStats build() {
            return new CatalogStats(totalMovies, totalBooks, averageMovieRating, averageBookRating, genres);
        }
    }
}
