package se.lexicon.workshop.DTOs;


import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.util.List;




public record OrderRequest(
        @NotBlank Long customerId,
        @NotBlank OrderRequest orderRequest,
        @NotNull List<OrderItemRequest> orderItems,

) {

    public record OrderItemRequest(
            @NotNull Long productId,
            @NotNull @Min(value = 1, message = "quantity must not be null") int quantity) {
    }
}
