package com.hexagonal.library.infraestructure.web.dto;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class BookRequestDto {
    @NotBlank (message = "Title is mandatory")
    @Size(min = 3, max = 200, message = "Title must be between 3 and 200 characters")   
    private String title;
    @NotBlank(message = "Author is mandatory")
    @Size(min = 5, max = 100, message = "Author must be between 5 and 100 characters")
    private String author;
    @NotBlank(message = "Category is mandatory")
    private String category;
    @Min(value = 0, message = "Stock must be at least 0")
    @Max(value = 10, message = "Stock must be at most 10")
    private Integer stock;
}
