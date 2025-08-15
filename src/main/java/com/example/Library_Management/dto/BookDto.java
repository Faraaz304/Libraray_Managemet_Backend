package com.example.Library_Management.dto;

import lombok.Data;

@Data
public class BookDto {
    private String title;
    private String author;
    private int quantity;
    private String isbn;
    private boolean isavailable;
}
