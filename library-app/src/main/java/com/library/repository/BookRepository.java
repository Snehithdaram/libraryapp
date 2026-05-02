package com.library.repository;

import com.library.entity.Book;
import com.library.entity.BookAuthorDTO;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface BookRepository extends JpaRepository<Book, Long> {

    /**
     * Find all books belonging to a specific author.
     */
    List<Book> findByAuthorId(Long authorId);

    /**
     * Find book by ISBN.
     */
    Optional<Book> findByIsbn(String isbn);

    /**
     * Find books by genre (case-insensitive).
     */
    List<Book> findByGenreIgnoreCase(String genre);

    /**
     * Find books whose title contains the given string.
     */
    List<Book> findByTitleContainingIgnoreCase(String title);

    /**
     * Custom JPQL INNER JOIN query that returns a flat DTO with both
     * Book and Author fields — satisfies the "inner join between both
     * entities" requirement.
     */
    @Query("SELECT new com.library.entity.BookAuthorDTO(" +
           "b.id, b.title, b.genre, b.publicationYear, b.price, " +
           "a.id, a.name, a.nationality) " +
           "FROM Book b INNER JOIN b.author a " +
           "ORDER BY a.name, b.title")
    List<BookAuthorDTO> findAllBooksWithAuthorDetails();

    /**
     * INNER JOIN filtered by genre.
     */
    @Query("SELECT new com.library.entity.BookAuthorDTO(" +
           "b.id, b.title, b.genre, b.publicationYear, b.price, " +
           "a.id, a.name, a.nationality) " +
           "FROM Book b INNER JOIN b.author a " +
           "WHERE LOWER(b.genre) = LOWER(:genre) " +
           "ORDER BY b.title")
    List<BookAuthorDTO> findBooksByGenreWithAuthorDetails(@Param("genre") String genre);

    /**
     * Find books published after a given year.
     */
    @Query("SELECT b FROM Book b WHERE b.publicationYear > :year ORDER BY b.publicationYear DESC")
    List<Book> findBooksPublishedAfter(@Param("year") int year);
}
