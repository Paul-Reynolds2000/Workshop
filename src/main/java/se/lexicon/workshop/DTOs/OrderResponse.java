package se.lexicon.workshop.DTOs;


import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;
import java.util.List;







public record OrderResponse(
        @NotNull Long OrderId,
        @NotNull String OrderStatus,
        List <OrderItemResponse> orderItems
)



{

    public record OrderItemResponse(
            @NotBlank Long productId,
            @NotBlank String productName,
            @NotBlank BigDecimal price,
            @NotBlank Long CategoryId,) {
    }
}
