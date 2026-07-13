package com.example.bai1.dto;

import jakarta.validation.constraints.Min;

public class BookUpdateStockDTO {

    @Min(value = 0, message = "Stock must be non-negative integer.")
    private Integer stock;

    public Integer getStock() {
        return stock;
    }

    public void setStock(Integer stock) {
        this.stock = stock;
    }
}
