package com.example.bai1.service;

import com.example.bai1.dto.BorrowCreateDTO;
import com.example.bai1.entity.Borrow;
import com.example.bai1.repository.BorrowRepository;
import org.springframework.stereotype.Service;

@Service
public class BorrowService {

    private final BorrowRepository borrowRepository;

    public BorrowService(BorrowRepository borrowRepository) {
        this.borrowRepository = borrowRepository;
    }

    public void createBorrow(BorrowCreateDTO dto) {

        Borrow borrow = new Borrow();

        borrow.setUsername(dto.getUsername());
        borrow.setBookId(dto.getBookId());

        borrowRepository.save(borrow);
    }

}
