package com.klu.libraryproject.controller;

import org.springframework.web.bind.annotation.*;
import org.springframework.http.ResponseEntity;
import org.springframework.http.HttpStatus;

import java.util.*;

@RestController
@RequestMapping("/books")
public class BookController {

    private List<Book> books = new ArrayList<>();
    private int idCounter = 200;

    // ADD BOOK
    @PostMapping
    public ResponseEntity<Book> addBook(@RequestBody Book b) {
        b.setId(++idCounter);
        b.setAvailable(true);
        b.setBorrowerName(null);
        books.add(b);
        return new ResponseEntity<>(b, HttpStatus.CREATED);
    }

    // GET ALL BOOKS
    @GetMapping
    public List<Book> getAll(@RequestParam(required = false) Boolean available) {
        if (available == null) return books;

        List<Book> result = new ArrayList<>();
        for (Book b : books) {
            if (b.isAvailable() == available) {
                result.add(b);
            }
        }
        return result;
    }

    // GET BY ID
    @GetMapping("/{id}")
    public ResponseEntity<?> getById(@PathVariable int id) {
        for (Book b : books) {
            if (b.getId() == id) {
                return ResponseEntity.ok(b);
            }
        }
        return ResponseEntity.status(404).body("Book not found");
    }

    // UPDATE / BORROW / RETURN
    @PutMapping("/{id}")
    public ResponseEntity<?> updateBook(@PathVariable int id,
                                        @RequestBody Book newBook) {
        for (Book b : books) {
            if (b.getId() == id) {
                b.setTitle(newBook.getTitle());
                b.setAuthor(newBook.getAuthor());
                b.setCategory(newBook.getCategory());
                b.setAvailable(newBook.isAvailable());
                b.setBorrowerName(newBook.getBorrowerName());
                return ResponseEntity.ok(b);
            }
        }
        return ResponseEntity.status(404).body("Book not found");
    }

    // DELETE BOOK
    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteBook(@PathVariable int id) {
        Iterator<Book> it = books.iterator();
        while (it.hasNext()) {
            if (it.next().getId() == id) {
                it.remove();
                return ResponseEntity.ok("Book deleted successfully");
            }
        }
        return ResponseEntity.status(404).body("Book not found");
    }

    // SEARCH
    @GetMapping("/search")
    public List<Book> search(
            @RequestParam(required = false) String title,
            @RequestParam(required = false) String author,
            @RequestParam(required = false) String category) {

        List<Book> result = new ArrayList<>();

        for (Book b : books) {
            boolean matchTitle =
                    (title == null || b.getTitle().toLowerCase().contains(title.toLowerCase()));
            boolean matchAuthor =
                    (author == null || b.getAuthor().toLowerCase().contains(author.toLowerCase()));
            boolean matchCategory =
                    (category == null || b.getCategory().equalsIgnoreCase(category));

            if (matchTitle && matchAuthor && matchCategory) {
                result.add(b);
            }
        }
        return result;
    }
}

/* ===== MODEL CLASS ===== */
class Book {

    private int id;
    private String title;
    private String author;
    private String category;
    private boolean available;
    private String borrowerName;

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getAuthor() { return author; }
    public void setAuthor(String author) { this.author = author; }

    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }

    public boolean isAvailable() { return available; }
    public void setAvailable(boolean available) { this.available = available; }

    public String getBorrowerName() { return borrowerName; }
    public void setBorrowerName(String borrowerName) {
        this.borrowerName = borrowerName;
    }
}
