package com.graphql.demo.resolver;

import com.graphql.demo.model.*;
import com.graphql.demo.service.BookService;
import com.graphql.demo.service.MovieService;

import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.MutationMapping;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.stereotype.Controller;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Stream;

@Controller
public class CatalogResolver {

    private final MovieService movieService;
    private final BookService bookService;

    public CatalogResolver(MovieService movieService, BookService bookService) {
        this.movieService = movieService;
        this.bookService = bookService;
    }

    @QueryMapping
    public List<Movie> movies() {
        return movieService.findAll();
    }

    @QueryMapping
    public Movie movie(@Argument String id) {
        return movieService.findById(Long.parseLong(id)).orElse(null);
    }

    @QueryMapping
    public List<Movie> moviesByGenre(@Argument String genre) {
        return movieService.findByGenre(genre);
    }

    @QueryMapping
    public List<Movie> moviesByRating(@Argument Double minRating) {
        return movieService.findByMinRating(minRating);
    }

    @QueryMapping
    public List<Book> books() {
        return bookService.findAll();
    }

    @QueryMapping
    public Book book(@Argument String id) {
        return bookService.findById(Long.parseLong(id)).orElse(null);
    }

    @QueryMapping
    public List<Book> booksByAuthor(@Argument String author) {
        return bookService.findByAuthor(author);
    }

    @QueryMapping
    public List<Book> booksByGenre(@Argument String genre) {
        return bookService.findByGenre(genre);
    }

    @QueryMapping
    public List<SearchResult> search(@Argument String term, @Argument String category) {
        List<SearchResult> results = new ArrayList<>();

        boolean includeMovies = category == null || category.equalsIgnoreCase("MOVIE");
        boolean includeBooks = category == null || category.equalsIgnoreCase("BOOK");

        if (includeMovies) {
            movieService.search(term).stream()
                    .map(movie -> SearchResult.builder()
                            .type("MOVIE")
                            .movie(movie)
                            .build())
                    .forEach(results::add);
        }

        if (includeBooks) {
            bookService.search(term).stream()
                    .map(book -> SearchResult.builder()
                            .type("BOOK")
                            .book(book)
                            .build())
                    .forEach(results::add);
        }

        return results;
    }

    @QueryMapping
    public CatalogStats catalogStats() {

        List<String> genres = Stream.concat(
                movieService.findAllGenres().stream(),
                bookService.findAllGenres().stream()).distinct().sorted().toList();

        return CatalogStats.builder()
                .totalMovies((int) movieService.count())
                .totalBooks((int) bookService.count())
                .averageMovieRating(movieService.findAverageRating())
                .averageBookRating(bookService.findAverageRating())
                .genres(genres)
                .build();
    }

    @MutationMapping
    public Movie addMovie(
            @Argument String title,
            @Argument String description,
            @Argument String director,
            @Argument Integer duration,
            @Argument String genre,
            @Argument Double rating,
            @Argument String imageUrl) {

        Movie movie = Movie.builder()
                .title(title)
                .description(description)
                .director(director)
                .duration(duration)
                .genre(genre)
                .rating(rating)
                .category("MOVIE")
                .imageUrl(imageUrl)
                .build();

        return movieService.save(movie);
    }

    @MutationMapping
    public Book addBook(
            @Argument String title,
            @Argument String description,
            @Argument String author,
            @Argument Integer pages,
            @Argument String genre,
            @Argument Double rating,
            @Argument String isbn,
            @Argument String imageUrl) {

        Book book = Book.builder()
                .title(title)
                .description(description)
                .author(author)
                .pages(pages)
                .genre(genre)
                .rating(rating)
                .isbn(isbn)
                .category("BOOK")
                .imageUrl(imageUrl)
                .build();

        return bookService.save(book);
    }
}
