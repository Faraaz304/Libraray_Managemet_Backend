package com.example.Library_Management.controller;

import com.example.Library_Management.dto.BookDto;
import com.example.Library_Management.entity.Book;
import com.example.Library_Management.service.BookService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/books")
public class BookController {
    @Autowired
    private BookService bookService;


    @GetMapping("/getallbooks")
    public ResponseEntity<List<Book>>  getAllBooks() {
        return ResponseEntity.ok(bookService.getAllBooks());
    }
    @GetMapping("/getbookbyid/{id}")
    public ResponseEntity<Book> getBooksById(@PathVariable Long id) {
        return ResponseEntity.ok(bookService.getBookById(id));
    }
    @PostMapping("/addbook")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Book> addBook(@RequestBody BookDto bookdto) {
        return ResponseEntity.ok(bookService.addBook(BookDto));
    }
    @PutMapping("updateBook/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Book> updateBook(@PathVariable Long id ,@RequestBody BookDto bookdto) {
        return ResponseEntity.ok(bookService.updateBook(id ,BookDto));
    }

    @DeleteMapping("/delete/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Void> DeleteBook(@PathVariable Long id) {
        bookService.DeleteBookById(id);
        return ResponseEntity.ok().build();
    }

}
