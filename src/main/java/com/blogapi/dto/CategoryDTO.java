package com.blogapi.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class CategoryDTO {
    private Long id;
    
    @NotBlank(message = "Category name cannot be empty")
    private String name;
    
    private String description;
}
