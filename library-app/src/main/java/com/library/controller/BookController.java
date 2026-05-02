package com.library.controller;

import com.library.entity.Book;
import com.library.entity.BookAuthorDTO;
import com.library.service.AuthorService;
import com.library.service.BookService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;

@Controller
@RequestMapping("/books")
public class BookController {

    private final BookService bookService;
    private final AuthorService authorService;

    public BookController(BookService bookService, AuthorService authorService) {
        this.bookService = bookService;
        this.authorService = authorService;
    }

    // ─── LIST (uses INNER JOIN DTO) ──────────────────────────────────────────

    @GetMapping
    public String listBooks(@RequestParam(required = false) String genre, Model model) {
        List<BookAuthorDTO> books;
        if (genre != null && !genre.isBlank()) {
            books = bookService.findByGenreWithAuthorDetails(genre);
            model.addAttribute("filterGenre", genre);
        } else {
            books = bookService.findAllBooksWithAuthorDetails();
        }
        model.addAttribute("books", books);
        return "books/list";
    }

    // ─── CREATE ─────────────────────────────────────────────────────────────

    @GetMapping("/new")
    public String showCreateForm(Model model) {
        model.addAttribute("book", new Book());
        model.addAttribute("authors", authorService.findAll());
        model.addAttribute("formTitle", "Add New Book");
        model.addAttribute("action", "/books/new");
        return "books/form";
    }

    @PostMapping("/new")
    public String createBook(@Valid @ModelAttribute("book") Book book,
                             BindingResult result,
                             @RequestParam Long authorId,
                             Model model,
                             RedirectAttributes redirectAttrs) {
        if (result.hasErrors()) {
            model.addAttribute("authors", authorService.findAll());
            model.addAttribute("formTitle", "Add New Book");
            model.addAttribute("action", "/books/new");
            return "books/form";
        }
        try {
            bookService.save(book, authorId);
            redirectAttrs.addFlashAttribute("successMsg", "Book '" + book.getTitle() + "' added successfully!");
        } catch (IllegalArgumentException e) {
            model.addAttribute("errorMsg", e.getMessage());
            model.addAttribute("authors", authorService.findAll());
            model.addAttribute("formTitle", "Add New Book");
            model.addAttribute("action", "/books/new");
            return "books/form";
        }
        return "redirect:/books";
    }

    // ─── UPDATE ─────────────────────────────────────────────────────────────

    @GetMapping("/{id}/edit")
    public String showEditForm(@PathVariable Long id, Model model) {
        Book book = bookService.findById(id);
        model.addAttribute("book", book);
        model.addAttribute("authors", authorService.findAll());
        model.addAttribute("selectedAuthorId", book.getAuthor().getId());
        model.addAttribute("formTitle", "Edit Book");
        model.addAttribute("action", "/books/" + id + "/edit");
        return "books/form";
    }

    @PostMapping("/{id}/edit")
    public String updateBook(@PathVariable Long id,
                             @Valid @ModelAttribute("book") Book book,
                             BindingResult result,
                             @RequestParam Long authorId,
                             Model model,
                             RedirectAttributes redirectAttrs) {
        if (result.hasErrors()) {
            model.addAttribute("authors", authorService.findAll());
            model.addAttribute("selectedAuthorId", authorId);
            model.addAttribute("formTitle", "Edit Book");
            model.addAttribute("action", "/books/" + id + "/edit");
            return "books/form";
        }
        try {
            bookService.update(id, book, authorId);
            redirectAttrs.addFlashAttribute("successMsg", "Book updated successfully!");
        } catch (Exception e) {
            model.addAttribute("errorMsg", e.getMessage());
            model.addAttribute("authors", authorService.findAll());
            model.addAttribute("selectedAuthorId", authorId);
            model.addAttribute("formTitle", "Edit Book");
            model.addAttribute("action", "/books/" + id + "/edit");
            return "books/form";
        }
        return "redirect:/books";
    }

    // ─── DELETE ─────────────────────────────────────────────────────────────

    @PostMapping("/{id}/delete")
    public String deleteBook(@PathVariable Long id, RedirectAttributes redirectAttrs) {
        try {
            bookService.deleteById(id);
            redirectAttrs.addFlashAttribute("successMsg", "Book deleted.");
        } catch (Exception e) {
            redirectAttrs.addFlashAttribute("errorMsg", "Cannot delete book: " + e.getMessage());
        }
        return "redirect:/books";
    }
}
