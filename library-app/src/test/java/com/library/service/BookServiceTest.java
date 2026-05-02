package com.library.service;

import com.library.entity.Author;
import com.library.entity.Book;
import com.library.entity.BookAuthorDTO;
import com.library.repository.AuthorRepository;
import com.library.repository.BookRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.*;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class BookServiceTest {

    @Mock
    private BookRepository bookRepository;

    @Mock
    private AuthorRepository authorRepository;

    @InjectMocks
    private BookService bookService;

    private Author author;
    private Book book;

    @BeforeEach
    void setUp() {
        author = new Author("J.K. Rowling", "British", 1965, "Bio.");
        author.setId(1L);

        book = new Book("Harry Potter", "Fantasy", 1997, "ISBN-HP1", new BigDecimal("14.99"), author);
        book.setId(10L);
    }

    @Test
    @DisplayName("findAll returns all books")
    void findAll_returnsAllBooks() {
        when(bookRepository.findAll()).thenReturn(List.of(book));

        List<Book> result = bookService.findAll();

        assertThat(result).hasSize(1);
        verify(bookRepository).findAll();
    }

    @Test
    @DisplayName("findById returns book when found")
    void findById_returnsBook() {
        when(bookRepository.findById(10L)).thenReturn(Optional.of(book));

        Book result = bookService.findById(10L);

        assertThat(result.getTitle()).isEqualTo("Harry Potter");
    }

    @Test
    @DisplayName("findById throws when book not found")
    void findById_throwsWhenNotFound() {
        when(bookRepository.findById(99L)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> bookService.findById(99L))
            .isInstanceOf(RuntimeException.class)
            .hasMessageContaining("Book not found");
    }

    @Test
    @DisplayName("save persists book when author exists and ISBN unique")
    void save_whenAuthorExistsAndIsbnUnique_saves() {
        when(authorRepository.findById(1L)).thenReturn(Optional.of(author));
        when(bookRepository.findByIsbn("ISBN-HP1")).thenReturn(Optional.empty());
        when(bookRepository.save(any(Book.class))).thenReturn(book);

        Book saved = bookService.save(book, 1L);

        assertThat(saved).isNotNull();
        verify(bookRepository).save(book);
    }

    @Test
    @DisplayName("save throws when author not found")
    void save_whenAuthorNotFound_throws() {
        when(authorRepository.findById(99L)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> bookService.save(book, 99L))
            .isInstanceOf(IllegalArgumentException.class)
            .hasMessageContaining("Author not found");
    }

    @Test
    @DisplayName("save throws when ISBN already exists on a different book")
    void save_whenIsbnDuplicate_throws() {
        Book anotherBook = new Book("Other Book", "Fiction", 2000, "ISBN-HP1", new BigDecimal("10.00"), author);
        anotherBook.setId(99L); // different ID

        when(authorRepository.findById(1L)).thenReturn(Optional.of(author));
        when(bookRepository.findByIsbn("ISBN-HP1")).thenReturn(Optional.of(anotherBook));

        assertThatThrownBy(() -> bookService.save(book, 1L))
            .isInstanceOf(IllegalArgumentException.class)
            .hasMessageContaining("ISBN");
    }

    @Test
    @DisplayName("update modifies book fields and saves")
    void update_modifiesAndSaves() {
        Book updatedData = new Book("HP Updated", "Fantasy", 1998, "ISBN-HP1", new BigDecimal("16.00"), author);

        when(bookRepository.findById(10L)).thenReturn(Optional.of(book));
        when(authorRepository.findById(1L)).thenReturn(Optional.of(author));
        when(bookRepository.findByIsbn("ISBN-HP1")).thenReturn(Optional.of(book)); // same book, no conflict
        when(bookRepository.save(any(Book.class))).thenAnswer(inv -> inv.getArgument(0));

        Book result = bookService.update(10L, updatedData, 1L);

        assertThat(result.getTitle()).isEqualTo("HP Updated");
        assertThat(result.getPrice()).isEqualByComparingTo("16.00");
        verify(bookRepository).save(book);
    }

    @Test
    @DisplayName("deleteById delegates to repository")
    void deleteById_delegates() {
        doNothing().when(bookRepository).deleteById(10L);

        bookService.deleteById(10L);

        verify(bookRepository).deleteById(10L);
    }

    @Test
    @DisplayName("findAllBooksWithAuthorDetails returns DTO list (INNER JOIN)")
    void findAllBooksWithAuthorDetails_returnsDTOs() {
        BookAuthorDTO dto = new BookAuthorDTO(10L, "Harry Potter", "Fantasy", 1997,
            new BigDecimal("14.99"), 1L, "J.K. Rowling", "British");
        when(bookRepository.findAllBooksWithAuthorDetails()).thenReturn(List.of(dto));

        List<BookAuthorDTO> result = bookService.findAllBooksWithAuthorDetails();

        assertThat(result).hasSize(1);
        assertThat(result.get(0).getAuthorName()).isEqualTo("J.K. Rowling");
        assertThat(result.get(0).getBookTitle()).isEqualTo("Harry Potter");
    }

    @Test
    @DisplayName("findByAuthorId returns books for given author")
    void findByAuthorId_returnsBooks() {
        when(bookRepository.findByAuthorId(1L)).thenReturn(List.of(book));

        List<Book> result = bookService.findByAuthorId(1L);

        assertThat(result).hasSize(1);
    }
}
