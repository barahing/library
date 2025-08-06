package com.hexagonal.library.infraestructure.web.dto;

import com.hexagonal.library.domain.model.Category;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class BookResponseDto {
    
    private Long id;
    @NotBlank(message = "Title is mandatory")
    private String title;
    @Size(min = 5, max = 200, message = "Author must be between 5 and 200 characters")
    @NotBlank(message = "Author is mandatory")
    private String author;
    @NotBlank(message = "category is mandatory")
    @Size(min = 3, max = 50, message = "Category must be between 3 and 50 characters")
    private Category category;
    @NotBlank(message = "Stock is mandatory")
    @Min(value = 0, message = "Stock must be at least 0")
    private Integer stock;

    public BookResponseDto(Long id, String title, String author, Category category, Integer stock) {
        this.id = id;
        this.title = title;
        this.author = author;
        this.category = category;
        this.stock = stock;
    }
}
