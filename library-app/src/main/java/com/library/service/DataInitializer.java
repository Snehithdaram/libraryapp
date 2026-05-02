package com.library.service;

import com.library.entity.Author;
import com.library.entity.Book;
import com.library.repository.AuthorRepository;
import com.library.repository.BookRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;

/**
 * Populates the database with 10 Authors and 10 Books on application startup.
 */
@Component
public class DataInitializer implements CommandLineRunner {

    private final AuthorRepository authorRepository;
    private final BookRepository bookRepository;

    public DataInitializer(AuthorRepository authorRepository, BookRepository bookRepository) {
        this.authorRepository = authorRepository;
        this.bookRepository = bookRepository;
    }

    @Override
    public void run(String... args) {
        if (authorRepository.count() > 0) return; // avoid double-seeding on restart

        // --- 10 Authors ---
        Author a1 = authorRepository.save(new Author("George Orwell",      "British",   1903, "Eric Arthur Blair, known by his pen name George Orwell, was an English novelist and essayist."));
        Author a2 = authorRepository.save(new Author("J.K. Rowling",       "British",   1965, "British author best known for the Harry Potter fantasy series."));
        Author a3 = authorRepository.save(new Author("Leo Tolstoy",        "Russian",   1828, "One of the greatest authors of all time, known for War and Peace and Anna Karenina."));
        Author a4 = authorRepository.save(new Author("Gabriel García Márquez", "Colombian", 1927, "Nobel Prize-winning author, pioneer of magical realism."));
        Author a5 = authorRepository.save(new Author("Toni Morrison",      "American",  1931, "Nobel Prize-winning American novelist, editor and professor."));
        Author a6 = authorRepository.save(new Author("Haruki Murakami",    "Japanese",  1949, "Japanese writer known for his surreal and postmodern fiction."));
        Author a7 = authorRepository.save(new Author("Jane Austen",        "British",   1775, "English novelist known primarily for her six major novels."));
        Author a8 = authorRepository.save(new Author("Fyodor Dostoevsky",  "Russian",   1821, "Russian novelist, short story writer, essayist and journalist."));
        Author a9 = authorRepository.save(new Author("Chimamanda Ngozi Adichie", "Nigerian", 1977, "Nigerian author known for her acclaimed novels and feminist essays."));
        Author a10= authorRepository.save(new Author("Isabel Allende",     "Chilean",   1942, "Chilean-American novelist known for magical realism."));

        // --- 10 Books ---
        bookRepository.save(new Book("1984",                        "Dystopian Fiction", 1949, "978-0451524935", new BigDecimal("12.99"), a1));
        bookRepository.save(new Book("Harry Potter and the Philosopher's Stone", "Fantasy", 1997, "978-0747532699", new BigDecimal("14.99"), a2));
        bookRepository.save(new Book("War and Peace",               "Historical Fiction", 1869, "978-1400079988", new BigDecimal("18.50"), a3));
        bookRepository.save(new Book("One Hundred Years of Solitude","Magical Realism",  1967, "978-0060883287", new BigDecimal("15.99"), a4));
        bookRepository.save(new Book("Beloved",                     "Historical Fiction", 1987, "978-1400033416", new BigDecimal("13.49"), a5));
        bookRepository.save(new Book("Norwegian Wood",              "Literary Fiction",  1987, "978-0375704024", new BigDecimal("13.99"), a6));
        bookRepository.save(new Book("Pride and Prejudice",         "Romance",           1813, "978-0141439518", new BigDecimal("9.99"),  a7));
        bookRepository.save(new Book("Crime and Punishment",        "Psychological Fiction", 1866, "978-0486415871", new BigDecimal("10.99"), a8));
        bookRepository.save(new Book("Purple Hibiscus",             "Literary Fiction",  2003, "978-1616953065", new BigDecimal("14.00"), a9));
        bookRepository.save(new Book("The House of the Spirits",    "Magical Realism",   1982, "978-1501117015", new BigDecimal("15.00"), a10));

        System.out.println("==> Sample data loaded: 10 authors, 10 books.");
    }
}
