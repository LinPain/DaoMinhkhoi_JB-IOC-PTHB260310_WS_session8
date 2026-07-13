package com.example.bai1.dto;

import com.example.bai1.annotation.ExistingBookId;
import jakarta.validation.constraints.NotBlank;

public class BorrowCreateDTO {

    @NotBlank(message = "Username cannot be blank")
    private String username;

    @ExistingBookId
    private Long bookId;

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public Long getBookId() {
        return bookId;
    }

    public void setBookId(Long bookId) {
        this.bookId = bookId;
    }
}