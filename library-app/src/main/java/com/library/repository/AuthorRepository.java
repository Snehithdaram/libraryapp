package com.library.repository;

import com.library.entity.Author;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface AuthorRepository extends JpaRepository<Author, Long> {

    /**
     * Find author by exact name (case-insensitive).
     */
    Optional<Author> findByNameIgnoreCase(String name);

    /**
     * Find all authors by nationality.
     */
    List<Author> findByNationalityIgnoreCase(String nationality);

    /**
     * Find authors whose name contains the given string.
     */
    List<Author> findByNameContainingIgnoreCase(String name);

    /**
     * Custom JPQL query: fetch authors who have at least one book —
     * implements the INNER JOIN requirement.
     */
    @Query("SELECT DISTINCT a FROM Author a INNER JOIN a.books b")
    List<Author> findAuthorsWithBooks();

    /**
     * Count books per author using an aggregation query.
     */
    @Query("SELECT a.name, COUNT(b) FROM Author a INNER JOIN a.books b GROUP BY a.id, a.name ORDER BY COUNT(b) DESC")
    List<Object[]> countBooksPerAuthor();
}
