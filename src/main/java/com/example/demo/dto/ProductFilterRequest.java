package com.example.demo.dto;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ProductFilterRequest {

    @Min(value = 0, message = "Page number must be non-negative")
    @Builder.Default
    private Integer page = 0;

    @Positive(message = "Page size must be positive")
    @Max(value = 100, message = "Page size must not exceed 100")
    @Builder.Default
    private Integer size = 10;

    @Pattern(regexp = "^(name|price|description|createdAt)$", 
             message = "Sort field must be one of: name, price, description, createdAt")
    @Builder.Default
    private String sortBy = "id";

    @Pattern(regexp = "^(asc|desc)$", message = "Sort direction must be 'asc' or 'desc'")
    @Builder.Default
    private String sortDir = "asc";

    private String name;

    private String description;

    @Positive(message = "Minimum price must be positive")
    private Double minPrice;

    @Positive(message = "Maximum price must be positive")
    private Double maxPrice;

    private Long categoryId;
}
