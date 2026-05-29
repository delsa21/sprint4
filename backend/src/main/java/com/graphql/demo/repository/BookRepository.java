package com.graphql.demo.repository;

import com.graphql.demo.model.Book;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface BookRepository extends JpaRepository<Book, Long> {

    List<Book> findByAuthorIgnoreCase(String author);

    List<Book> findByGenreIgnoreCase(String genre);

    @Query("SELECT b FROM Book b WHERE " +
            "LOWER(b.title) LIKE LOWER(CONCAT('%', :term, '%')) OR " +
            "LOWER(b.description) LIKE LOWER(CONCAT('%', :term, '%')) OR " +
            "LOWER(b.author) LIKE LOWER(CONCAT('%', :term, '%')) OR " +
            "LOWER(b.genre) LIKE LOWER(CONCAT('%', :term, '%'))")
    List<Book> searchByTerm(@Param("term") String term);

    @Query("SELECT DISTINCT b.genre FROM Book b WHERE b.genre IS NOT NULL")
    List<String> findAllGenres();

    @Query("SELECT AVG(b.rating) FROM Book b WHERE b.rating IS NOT NULL")
    Double findAverageRating();
}
