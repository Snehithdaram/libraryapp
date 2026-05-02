package com.library.service;

import com.library.entity.Author;
import com.library.repository.AuthorRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.*;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class AuthorServiceTest {

    @Mock
    private AuthorRepository authorRepository;

    @InjectMocks
    private AuthorService authorService;

    private Author author;

    @BeforeEach
    void setUp() {
        author = new Author("George Orwell", "British", 1903, "Novelist.");
        author.setId(1L);
    }

    @Test
    @DisplayName("findAll delegates to repository")
    void findAll_delegatesToRepository() {
        when(authorRepository.findAll()).thenReturn(List.of(author));

        List<Author> result = authorService.findAll();

        assertThat(result).hasSize(1);
        assertThat(result.get(0).getName()).isEqualTo("George Orwell");
        verify(authorRepository, times(1)).findAll();
    }

    @Test
    @DisplayName("findById returns author when found")
    void findById_returnsAuthor() {
        when(authorRepository.findById(1L)).thenReturn(Optional.of(author));

        Author result = authorService.findById(1L);

        assertThat(result.getName()).isEqualTo("George Orwell");
    }

    @Test
    @DisplayName("findById throws RuntimeException when not found")
    void findById_throwsWhenNotFound() {
        when(authorRepository.findById(99L)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> authorService.findById(99L))
            .isInstanceOf(RuntimeException.class)
            .hasMessageContaining("Author not found");
    }

    @Test
    @DisplayName("save persists new author when name is unique")
    void save_whenNameUnique_savesSuccessfully() {
        when(authorRepository.findByNameIgnoreCase("George Orwell")).thenReturn(Optional.empty());
        when(authorRepository.save(any(Author.class))).thenReturn(author);

        Author saved = authorService.save(author);

        assertThat(saved).isNotNull();
        verify(authorRepository).save(author);
    }

    @Test
    @DisplayName("save throws IllegalArgumentException when name already exists")
    void save_whenNameDuplicate_throwsException() {
        Author existing = new Author("George Orwell", "British", 1903, "Bio.");
        existing.setId(99L); // different ID
        when(authorRepository.findByNameIgnoreCase("George Orwell")).thenReturn(Optional.of(existing));

        assertThatThrownBy(() -> authorService.save(author))
            .isInstanceOf(IllegalArgumentException.class)
            .hasMessageContaining("already exists");
    }

    @Test
    @DisplayName("update modifies author fields and saves")
    void update_modifiesAndSaves() {
        Author updated = new Author("Eric Blair", "British", 1903, "Updated bio.");

        when(authorRepository.findById(1L)).thenReturn(Optional.of(author));
        when(authorRepository.save(any(Author.class))).thenAnswer(inv -> inv.getArgument(0));

        Author result = authorService.update(1L, updated);

        assertThat(result.getName()).isEqualTo("Eric Blair");
        assertThat(result.getBiography()).isEqualTo("Updated bio.");
        verify(authorRepository).save(author);
    }

    @Test
    @DisplayName("deleteById delegates to repository")
    void deleteById_delegates() {
        doNothing().when(authorRepository).deleteById(1L);

        authorService.deleteById(1L);

        verify(authorRepository, times(1)).deleteById(1L);
    }

    @Test
    @DisplayName("findAuthorsWithBooks returns INNER JOIN result")
    void findAuthorsWithBooks_returnsCorrectList() {
        when(authorRepository.findAuthorsWithBooks()).thenReturn(List.of(author));

        List<Author> result = authorService.findAuthorsWithBooks();

        assertThat(result).containsExactly(author);
    }
}
