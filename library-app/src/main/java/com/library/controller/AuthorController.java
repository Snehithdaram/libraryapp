package com.library.controller;

import com.library.entity.Author;
import com.library.service.AuthorService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;

@Controller
@RequestMapping("/authors")
public class AuthorController {

    private final AuthorService authorService;

    public AuthorController(AuthorService authorService) {
        this.authorService = authorService;
    }

    // ─── LIST ───────────────────────────────────────────────────────────────

    @GetMapping
    public String listAuthors(Model model) {
        List<Author> authors = authorService.findAll();
        model.addAttribute("authors", authors);
        model.addAttribute("bookCounts", authorService.getBookCountsPerAuthor());
        return "authors/list";
    }

    // ─── CREATE ─────────────────────────────────────────────────────────────

    @GetMapping("/new")
    public String showCreateForm(Model model) {
        model.addAttribute("author", new Author());
        model.addAttribute("formTitle", "Add New Author");
        model.addAttribute("action", "/authors/new");
        return "authors/form";
    }

    @PostMapping("/new")
    public String createAuthor(@Valid @ModelAttribute("author") Author author,
                               BindingResult result,
                               Model model,
                               RedirectAttributes redirectAttrs) {
        if (result.hasErrors()) {
            model.addAttribute("formTitle", "Add New Author");
            model.addAttribute("action", "/authors/new");
            return "authors/form";
        }
        try {
            authorService.save(author);
            redirectAttrs.addFlashAttribute("successMsg", "Author '" + author.getName() + "' added successfully!");
        } catch (IllegalArgumentException e) {
            model.addAttribute("errorMsg", e.getMessage());
            model.addAttribute("formTitle", "Add New Author");
            model.addAttribute("action", "/authors/new");
            return "authors/form";
        }
        return "redirect:/authors";
    }

    // ─── UPDATE ─────────────────────────────────────────────────────────────

    @GetMapping("/{id}/edit")
    public String showEditForm(@PathVariable Long id, Model model) {
        Author author = authorService.findById(id);
        model.addAttribute("author", author);
        model.addAttribute("formTitle", "Edit Author");
        model.addAttribute("action", "/authors/" + id + "/edit");
        return "authors/form";
    }

    @PostMapping("/{id}/edit")
    public String updateAuthor(@PathVariable Long id,
                               @Valid @ModelAttribute("author") Author author,
                               BindingResult result,
                               Model model,
                               RedirectAttributes redirectAttrs) {
        if (result.hasErrors()) {
            model.addAttribute("formTitle", "Edit Author");
            model.addAttribute("action", "/authors/" + id + "/edit");
            return "authors/form";
        }
        try {
            authorService.update(id, author);
            redirectAttrs.addFlashAttribute("successMsg", "Author updated successfully!");
        } catch (Exception e) {
            model.addAttribute("errorMsg", e.getMessage());
            model.addAttribute("formTitle", "Edit Author");
            model.addAttribute("action", "/authors/" + id + "/edit");
            return "authors/form";
        }
        return "redirect:/authors";
    }

    // ─── DELETE ─────────────────────────────────────────────────────────────

    @PostMapping("/{id}/delete")
    public String deleteAuthor(@PathVariable Long id, RedirectAttributes redirectAttrs) {
        try {
            authorService.deleteById(id);
            redirectAttrs.addFlashAttribute("successMsg", "Author deleted.");
        } catch (Exception e) {
            redirectAttrs.addFlashAttribute("errorMsg", "Cannot delete author: " + e.getMessage());
        }
        return "redirect:/authors";
    }
}
