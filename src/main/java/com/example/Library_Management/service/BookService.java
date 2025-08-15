package com.example.Library_Management.service;

import com.example.Library_Management.dto.BookDto;
import com.example.Library_Management.entity.Book;
import com.example.Library_Management.repository.BookRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;


import java.util.List;

@Service
public class BookService {
    @Autowired
    private BookRepository bookRepository;

    public List<Book> GetAllBooks(Long id) {
        return bookRepository.findById(id);
    }
    public Book GetBookById(Long id) {
        Book book = bookRepository.findById(id).orElseThrow(() -> new RuntimeException("Book Not Found"));
        return book;
    }
    public Book addBook(BookDto bookDto) {
        Book book = new Book();
        book.setAuthor(bookDto.getAuthor());
        book.setIsbn(bookDto.getIsbn());
        book.setTitle(bookDto.getTitle());
        book.isAvailable(bookDto.isIsavailable());
        book.setQuantity(bookDto.getQuantity());
        return  bookRepository.save(book);
    }

    public updateBook(Long id BookDto bookDto){
        Book book = bookRepository.findById(id).orElseThrow(() -> new RuntimeException("Book Not Found"));

        book.setAuthor(bookDto.getAuthor());
        book.setIsbn(bookDto.getIsbn());
        book.setTitle(bookDto.getTitle());
        book.isAvailable(bookDto.isIsavailable());
        book.setQuantity(bookDto.getQuantity());

        bookRepository.save(book);
    }
    public void deleteBook(Long id){
        bookRepository.deleteById(id);
    }
}
