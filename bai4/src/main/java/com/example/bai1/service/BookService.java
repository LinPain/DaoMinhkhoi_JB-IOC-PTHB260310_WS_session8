package com.example.bai1.service;

import com.example.bai1.dto.BookUpdateStockDTO;
import com.example.bai1.entity.Book;
import com.example.bai1.exception.ResourceNotFoundException;
import com.example.bai1.repository.BookRepository;
import org.springframework.stereotype.Service;

@Service
public class BookService {

    private final BookRepository bookRepository;

    public BookService(BookRepository bookRepository) {
        this.bookRepository = bookRepository;
    }

    public Book getBookById(Long id) {

        return bookRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Book with id " + id + " not found"));
    }

}