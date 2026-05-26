package com.financetracker.finance_tracker.dto;

import com.financetracker.finance_tracker.model.Category.CategoryType;
import jakarta.validation.constraints.*;
import lombok.Data;

@Data
public class CategoryDTO {

    @NotBlank(message = "Category name is required")
    private String name;

    @NotNull(message = "Category type is required")
    private CategoryType type;

    private String description;
}