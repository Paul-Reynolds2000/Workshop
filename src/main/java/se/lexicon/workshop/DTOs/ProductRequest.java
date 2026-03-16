package se.lexicon.workshop.DTOs;


import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.DecimalMin;

import java.math.BigDecimal;



public record ProductRequest (@NotBlank String ProductName,
                              @NotNull @DecimalMin("0.0") BigDecimal price,
                              @NotNull Long categoryId) {
}
