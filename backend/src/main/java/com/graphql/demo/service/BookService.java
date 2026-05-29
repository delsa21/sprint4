package com.graphql.demo.service;

import com.graphql.demo.model.Book;
import com.graphql.demo.observer.QueryEventManager;
import com.graphql.demo.repository.BookRepository;

import org.springframework.lang.NonNull;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class BookService {

    private final BookRepository bookRepository;
    private final QueryEventManager queryEventManager;

    public BookService(BookRepository bookRepository, QueryEventManager queryEventManager) {
        this.bookRepository = bookRepository;
        this.queryEventManager = queryEventManager;
    }

    public List<Book> findAll() {
        List<Book> results = bookRepository.findAll();
        queryEventManager.notifyObservers("BOOKS_ALL", "all", results.size());
        return results;
    }

    public Optional<Book> findById(Long id) {
        Optional<Book> result = bookRepository.findById(id);
        queryEventManager.notifyObservers("BOOK_BY_ID", String.valueOf(id), result.isPresent() ? 1 : 0);
        return result;
    }

    public List<Book> findByAuthor(String author) {
        List<Book> results = bookRepository.findByAuthorIgnoreCase(author);
        queryEventManager.notifyObservers("BOOKS_BY_AUTHOR", author, results.size());
        return results;
    }

    public List<Book> findByGenre(String genre) {
        List<Book> results = bookRepository.findByGenreIgnoreCase(genre);
        queryEventManager.notifyObservers("BOOKS_BY_GENRE", genre, results.size());
        return results;
    }

    public List<Book> search(String term) {
        List<Book> results = bookRepository.searchByTerm(term);
        queryEventManager.notifyObservers("BOOKS_SEARCH", term, results.size());
        return results;
    }

    public Book save(@NonNull Book book) {
        Book saved = bookRepository.save(book);
        queryEventManager.notifyObservers("BOOK_CREATED", saved.getTitle(), 1);
        return saved;
    }

    public List<String> findAllGenres() {
        return bookRepository.findAllGenres();
    }

    public Double findAverageRating() {
        return bookRepository.findAverageRating();
    }

    public long count() {
        return bookRepository.count();
    }
}
