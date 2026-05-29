package com.graphql.demo.model;

public class SearchResult {

    private String type;

    private Movie movie;

    private Book book;

    public SearchResult() {
    }

    public SearchResult(String type, Movie movie, Book book) {
        this.type = type;
        this.movie = movie;
        this.book = book;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public Movie getMovie() {
        return movie;
    }

    public void setMovie(Movie movie) {
        this.movie = movie;
    }

    public Book getBook() {
        return book;
    }

    public void setBook(Book book) {
        this.book = book;
    }

    public static SearchResultBuilder builder() {
        return new SearchResultBuilder();
    }

    public static class SearchResultBuilder {
        private String type;
        private Movie movie;
        private Book book;

        public SearchResultBuilder type(String type) {
            this.type = type;
            return this;
        }

        public SearchResultBuilder movie(Movie movie) {
            this.movie = movie;
            return this;
        }

        public SearchResultBuilder book(Book book) {
            this.book = book;
            return this;
        }

        public SearchResult build() {
            return new SearchResult(type, movie, book);
        }
    }
}
