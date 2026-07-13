package com.example.bai1.controller;

import com.example.bai1.dto.BookCreateDTO;
import com.example.bai1.service.BookService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.io.IOException;

@RestController
@RequestMapping("/api/books")
public class BookController {

    private final BookService bookService;

    public BookController(BookService bookService) {
        this.bookService = bookService;
    }

    @PostMapping
    public ResponseEntity<String> createBook(
            @ModelAttribute BookCreateDTO dto
    ) throws IOException {

        bookService.createBook(dto);

        return ResponseEntity.ok("Book created successfully");
    }
}
