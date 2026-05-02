package com.library.repository;

import com.library.entity.Author;
import com.library.entity.Book;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.*;

@DataJpaTest
class AuthorRepositoryTest {

    @Autowired
    private AuthorRepository authorRepository;

    @Autowired
    private BookRepository bookRepository;

    private Author savedAuthor;

    @BeforeEach
    void setUp() {
        bookRepository.deleteAll();
        authorRepository.deleteAll();
        savedAuthor = authorRepository.save(
            new Author("Test Author", "British", 1970, "A test biography."));
    }

    @Test
    @DisplayName("findAll returns persisted authors")
    void findAll_returnsSavedAuthors() {
        List<Author> all = authorRepository.findAll();
        assertThat(all).hasSize(1);
        assertThat(all.get(0).getName()).isEqualTo("Test Author");
    }

    @Test
    @DisplayName("findById returns correct author")
    void findById_returnsAuthor() {
        Optional<Author> found = authorRepository.findById(savedAuthor.getId());
        assertThat(found).isPresent();
        assertThat(found.get().getNationality()).isEqualTo("British");
    }

    @Test
    @DisplayName("findByNameIgnoreCase is case-insensitive")
    void findByNameIgnoreCase_matchesRegardlessOfCase() {
        Optional<Author> found = authorRepository.findByNameIgnoreCase("test author");
        assertThat(found).isPresent();
        assertThat(found.get().getId()).isEqualTo(savedAuthor.getId());
    }

    @Test
    @DisplayName("findByNameContainingIgnoreCase returns partial matches")
    void findByNameContaining_returnsPartialMatch() {
        List<Author> results = authorRepository.findByNameContainingIgnoreCase("test");
        assertThat(results).hasSize(1);
    }

    @Test
    @DisplayName("findByNationalityIgnoreCase filters by nationality")
    void findByNationality_filtersCorrectly() {
        authorRepository.save(new Author("Another", "American", 1980, "Bio."));
        List<Author> british = authorRepository.findByNationalityIgnoreCase("british");
        assertThat(british).hasSize(1);
        assertThat(british.get(0).getName()).isEqualTo("Test Author");
    }

    @Test
    @DisplayName("findAuthorsWithBooks returns only authors that have books (INNER JOIN)")
    void findAuthorsWithBooks_innerJoin() {
        // Author without a book should NOT appear
        Author noBooks = authorRepository.save(new Author("No Books Author", "French", 1990, "Bio."));

        // Add a book to savedAuthor
        Book b = new Book("Test Book", "Fiction", 2020, "ISBN-0001", new BigDecimal("10.00"), savedAuthor);
        bookRepository.save(b);

        List<Author> withBooks = authorRepository.findAuthorsWithBooks();
        assertThat(withBooks).hasSize(1);
        assertThat(withBooks.get(0).getId()).isEqualTo(savedAuthor.getId());
    }

    @Test
    @DisplayName("save persists new author")
    void save_persistsAuthor() {
        Author newAuthor = new Author("New Writer", "Australian", 1985, "New bio.");
        Author saved = authorRepository.save(newAuthor);
        assertThat(saved.getId()).isNotNull();
        assertThat(authorRepository.count()).isEqualTo(2);
    }

    @Test
    @DisplayName("delete removes author from DB")
    void delete_removesAuthor() {
        authorRepository.deleteById(savedAuthor.getId());
        assertThat(authorRepository.findById(savedAuthor.getId())).isEmpty();
    }
}
