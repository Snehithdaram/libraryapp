package com.library.service;

import com.library.entity.Author;
import com.library.repository.AuthorRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class AuthorService {

    private final AuthorRepository authorRepository;

    public AuthorService(AuthorRepository authorRepository) {
        this.authorRepository = authorRepository;
    }

    /** Retrieve all authors. */
    @Transactional(readOnly = true)
    public List<Author> findAll() {
        return authorRepository.findAll();
    }

    /** Find a single author by ID, throws if not found. */
    @Transactional(readOnly = true)
    public Author findById(Long id) {
        return authorRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Author not found with id: " + id));
    }

    /** Save a new author. Throws if name already exists. */
    public Author save(Author author) {
        Optional<Author> existing = authorRepository.findByNameIgnoreCase(author.getName());
        if (existing.isPresent() && !existing.get().getId().equals(author.getId())) {
            throw new IllegalArgumentException("An author with the name '" + author.getName() + "' already exists.");
        }
        return authorRepository.save(author);
    }

    /** Update an existing author. */
    public Author update(Long id, Author updated) {
        Author existing = findById(id);
        existing.setName(updated.getName());
        existing.setNationality(updated.getNationality());
        existing.setBirthYear(updated.getBirthYear());
        existing.setBiography(updated.getBiography());
        return authorRepository.save(existing);
    }

    /** Delete an author by ID. */
    public void deleteById(Long id) {
        authorRepository.deleteById(id);
    }

    /** Authors who have at least one book. */
    @Transactional(readOnly = true)
    public List<Author> findAuthorsWithBooks() {
        return authorRepository.findAuthorsWithBooks();
    }

    /** Search authors by name fragment. */
    @Transactional(readOnly = true)
    public List<Author> searchByName(String name) {
        return authorRepository.findByNameContainingIgnoreCase(name);
    }

    /** Book counts per author. */
    @Transactional(readOnly = true)
    public List<Object[]> getBookCountsPerAuthor() {
        return authorRepository.countBooksPerAuthor();
    }
}
