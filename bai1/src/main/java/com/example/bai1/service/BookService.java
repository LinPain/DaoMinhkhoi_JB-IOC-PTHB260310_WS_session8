package com.example.bai1.service;

import com.example.bai1.dto.BookCreateDTO;
import com.example.bai1.entity.Book;
import com.example.bai1.repository.BookRepository;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.util.UUID;

@Service
public class BookService {

    private final BookRepository bookRepository;

    private static final String UPLOAD_DIR = "uploads/";

    public BookService(BookRepository bookRepository) {
        this.bookRepository = bookRepository;
    }

    public void createBook(BookCreateDTO dto) throws IOException {

        File folder = new File(UPLOAD_DIR);

        if (!folder.exists()) {
            folder.mkdirs();
        }

        MultipartFile image = dto.getCoverImage();

        String fileName = UUID.randomUUID() + "_" + image.getOriginalFilename();

        File destination = new File(folder, fileName);

        image.transferTo(destination);

        Book book = new Book();
        book.setTitle(dto.getTitle());
        book.setAuthor(dto.getAuthor());
        book.setStock(dto.getStock());
        book.setCoverUrl(fileName);

        bookRepository.save(book);
    }
}
