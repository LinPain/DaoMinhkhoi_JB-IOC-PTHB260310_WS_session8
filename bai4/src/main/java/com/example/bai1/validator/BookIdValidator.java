package com.example.bai1.validator;

import com.example.bai1.annotation.ExistingBookId;
import com.example.bai1.repository.BookRepository;
import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;
import org.springframework.stereotype.Component;

@Component
public class BookIdValidator
        implements ConstraintValidator<ExistingBookId, Long> {

    private final BookRepository bookRepository;

    public BookIdValidator(BookRepository bookRepository) {
        this.bookRepository = bookRepository;
    }

    @Override
    public boolean isValid(Long value,
                           ConstraintValidatorContext context) {

        if (value == null) {
            return true;
        }

        return bookRepository.existsById(value);
    }
}
