package com.graphql.demo.repository;

import com.graphql.demo.model.Movie;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface MovieRepository extends JpaRepository<Movie, Long> {

    List<Movie> findByGenreIgnoreCase(String genre);

    List<Movie> findByRatingGreaterThanEqual(Double minRating);

    @Query("SELECT m FROM Movie m WHERE " +
            "LOWER(m.title) LIKE LOWER(CONCAT('%', :term, '%')) OR " +
            "LOWER(m.description) LIKE LOWER(CONCAT('%', :term, '%')) OR " +
            "LOWER(m.director) LIKE LOWER(CONCAT('%', :term, '%')) OR " +
            "LOWER(m.genre) LIKE LOWER(CONCAT('%', :term, '%'))")
    List<Movie> searchByTerm(@Param("term") String term);

    @Query("SELECT DISTINCT m.genre FROM Movie m WHERE m.genre IS NOT NULL")
    List<String> findAllGenres();

    @Query("SELECT AVG(m.rating) FROM Movie m WHERE m.rating IS NOT NULL")
    Double findAverageRating();
}
