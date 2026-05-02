package com.library.repository;

import com.library.entity.Author;
import com.library.entity.Book;
import com.library.entity.BookAuthorDTO;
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
class BookRepositoryTest {

    @Autowired
    private BookRepository bookRepository;

    @Autowired
    private AuthorRepository authorRepository;

    private Author author;
    private Book savedBook;

    @BeforeEach
    void setUp() {
        bookRepository.deleteAll();
        authorRepository.deleteAll();

        author = authorRepository.save(new Author("Sample Author", "American", 1960, "Bio."));
        savedBook = bookRepository.save(
            new Book("Sample Book", "Fiction", 2000, "ISBN-111", new BigDecimal("15.00"), author));
    }

    @Test
    @DisplayName("findAll returns all persisted books")
    void findAll_returnsBooks() {
        assertThat(bookRepository.findAll()).hasSize(1);
    }

    @Test
    @DisplayName("findById returns correct book")
    void findById_returnsBook() {
        Optional<Book> found = bookRepository.findById(savedBook.getId());
        assertThat(found).isPresent();
        assertThat(found.get().getTitle()).isEqualTo("Sample Book");
    }

    @Test
    @DisplayName("findByIsbn returns correct book")
    void findByIsbn_returnsBook() {
        Optional<Book> found = bookRepository.findByIsbn("ISBN-111");
        assertThat(found).isPresent();
    }

    @Test
    @DisplayName("findByIsbn returns empty for unknown ISBN")
    void findByIsbn_returnsEmpty_whenNotFound() {
        Optional<Book> found = bookRepository.findByIsbn("UNKNOWN");
        assertThat(found).isEmpty();
    }

    @Test
    @DisplayName("findByGenreIgnoreCase filters correctly")
    void findByGenre_caseSensitive() {
        bookRepository.save(new Book("Sci-Fi Book", "Science Fiction", 2010, "ISBN-222", new BigDecimal("12.00"), author));
        List<Book> fiction = bookRepository.findByGenreIgnoreCase("fiction");
        assertThat(fiction).hasSize(1);
        assertThat(fiction.get(0).getTitle()).isEqualTo("Sample Book");
    }

    @Test
    @DisplayName("findByAuthorId returns books for a given author")
    void findByAuthorId_returnsBooks() {
        List<Book> books = bookRepository.findByAuthorId(author.getId());
        assertThat(books).hasSize(1);
    }

    @Test
    @DisplayName("findAllBooksWithAuthorDetails performs INNER JOIN and returns DTO")
    void findAllBooksWithAuthorDetails_innerJoin_returnsDTO() {
        List<BookAuthorDTO> dtos = bookRepository.findAllBooksWithAuthorDetails();
        assertThat(dtos).hasSize(1);

        BookAuthorDTO dto = dtos.get(0);
        assertThat(dto.getBookTitle()).isEqualTo("Sample Book");
        assertThat(dto.getAuthorName()).isEqualTo("Sample Author");
        assertThat(dto.getNationality()).isEqualTo("American");
        assertThat(dto.getGenre()).isEqualTo("Fiction");
    }

    @Test
    @DisplayName("findBooksByGenreWithAuthorDetails filters inner join by genre")
    void findBooksByGenre_withAuthorDetails_filters() {
        bookRepository.save(new Book("Another Book", "Mystery", 2015, "ISBN-333", new BigDecimal("11.00"), author));
        List<BookAuthorDTO> results = bookRepository.findBooksByGenreWithAuthorDetails("Fiction");
        assertThat(results).hasSize(1);
        assertThat(results.get(0).getBookTitle()).isEqualTo("Sample Book");
    }

    @Test
    @DisplayName("findBooksPublishedAfter filters by year")
    void findBooksPublishedAfter_filtersCorrectly() {
        bookRepository.save(new Book("New Book", "Drama", 2020, "ISBN-444", new BigDecimal("9.00"), author));
        List<Book> recent = bookRepository.findBooksPublishedAfter(2010);
        assertThat(recent).hasSize(1);
        assertThat(recent.get(0).getTitle()).isEqualTo("New Book");
    }

    @Test
    @DisplayName("delete removes book from DB")
    void delete_removesBook() {
        bookRepository.deleteById(savedBook.getId());
        assertThat(bookRepository.findById(savedBook.getId())).isEmpty();
    }
}
