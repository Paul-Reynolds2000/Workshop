package se.lexicon.workshop.DTOs;


import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;





public record ProductResponse {

    public record ProductResponse(
            @NotNull Long productId,
            @NotBlank String name,
            @NotBlank String description,
            @NotNull BigDecimal price,
            ) {
    }
}
