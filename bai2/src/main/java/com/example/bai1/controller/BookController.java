package com.example.bai1.controller;

import com.example.bai1.dto.BookCreateDTO;
import com.example.bai1.dto.BookUpdateStockDTO;
import com.example.bai1.service.BookService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/books")
public class BookController {

    private final BookService bookService;

    public BookController(BookService bookService) {
        this.bookService = bookService;
    }

    @PatchMapping("/update/{id}")
    public ResponseEntity<String> updateBook(
            @PathVariable Long id,
            @RequestBody @Valid BookUpdateStockDTO dto) {

        bookService.updateBook(id, dto);

        return ResponseEntity.ok("Book stock updated successfully.");
    }

}
