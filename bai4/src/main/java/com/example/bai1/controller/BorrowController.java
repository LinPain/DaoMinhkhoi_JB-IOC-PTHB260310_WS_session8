package com.example.bai1.controller;

import com.example.bai1.dto.BorrowCreateDTO;
import com.example.bai1.service.BorrowService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/borrows")
public class BorrowController {

    private final BorrowService borrowService;

    public BorrowController(BorrowService borrowService) {
        this.borrowService = borrowService;
    }

    @PostMapping
    public ResponseEntity<String> createBorrow(
            @RequestBody @Valid BorrowCreateDTO dto) {

        borrowService.createBorrow(dto);

        return ResponseEntity.ok("Borrow created successfully");
    }

}
