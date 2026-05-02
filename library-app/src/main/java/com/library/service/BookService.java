package com.library.service;

import com.library.entity.Author;
import com.library.entity.Book;
import com.library.entity.BookAuthorDTO;
import com.library.repository.AuthorRepository;
import com.library.repository.BookRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class BookService {

    private final BookRepository bookRepository;
    private final AuthorRepository authorRepository;

    public BookService(BookRepository bookRepository, AuthorRepository authorRepository) {
        this.bookRepository = bookRepository;
        this.authorRepository = authorRepository;
    }

    /** Retrieve all books. */
    @Transactional(readOnly = true)
    public List<Book> findAll() {
        return bookRepository.findAll();
    }

    /** Find a single book by ID, throws if not found. */
    @Transactional(readOnly = true)
    public Book findById(Long id) {
        return bookRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Book not found with id: " + id));
    }

    /**
     * Save a new book.
     * Validates that the ISBN is unique (if provided) and that the author exists.
     */
    public Book save(Book book, Long authorId) {
        Author author = authorRepository.findById(authorId)
                .orElseThrow(() -> new IllegalArgumentException("Author not found with id: " + authorId));

        if (book.getIsbn() != null && !book.getIsbn().isBlank()) {
            Optional<Book> existing = bookRepository.findByIsbn(book.getIsbn().trim());
            if (existing.isPresent() && !existing.get().getId().equals(book.getId())) {
                throw new IllegalArgumentException("A book with ISBN '" + book.getIsbn() + "' already exists.");
            }
        }
        book.setAuthor(author);
        return bookRepository.save(book);
    }

    /** Update an existing book. */
    public Book update(Long id, Book updated, Long authorId) {
        Book existing = findById(id);
        Author author = authorRepository.findById(authorId)
                .orElseThrow(() -> new IllegalArgumentException("Author not found with id: " + authorId));

        if (updated.getIsbn() != null && !updated.getIsbn().isBlank()) {
            Optional<Book> isbnConflict = bookRepository.findByIsbn(updated.getIsbn().trim());
            if (isbnConflict.isPresent() && !isbnConflict.get().getId().equals(id)) {
                throw new IllegalArgumentException("A book with ISBN '" + updated.getIsbn() + "' already exists.");
            }
        }

        existing.setTitle(updated.getTitle());
        existing.setGenre(updated.getGenre());
        existing.setPublicationYear(updated.getPublicationYear());
        existing.setIsbn(updated.getIsbn());
        existing.setPrice(updated.getPrice());
        existing.setAuthor(author);
        return bookRepository.save(existing);
    }

    /** Delete a book by ID. */
    public void deleteById(Long id) {
        bookRepository.deleteById(id);
    }

    /** INNER JOIN: all books with their author info as flat DTOs. */
    @Transactional(readOnly = true)
    public List<BookAuthorDTO> findAllBooksWithAuthorDetails() {
        return bookRepository.findAllBooksWithAuthorDetails();
    }

    /** Books filtered by genre with author info. */
    @Transactional(readOnly = true)
    public List<BookAuthorDTO> findByGenreWithAuthorDetails(String genre) {
        return bookRepository.findBooksByGenreWithAuthorDetails(genre);
    }

    /** Books by a specific author. */
    @Transactional(readOnly = true)
    public List<Book> findByAuthorId(Long authorId) {
        return bookRepository.findByAuthorId(authorId);
    }
}
