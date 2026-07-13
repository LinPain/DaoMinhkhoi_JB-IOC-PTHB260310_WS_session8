package com.example.bai1.repository;

import com.example.bai1.entity.Borrow;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BorrowRepository
        extends JpaRepository<Borrow, Long> {
}
