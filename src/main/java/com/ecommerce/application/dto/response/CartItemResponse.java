package com.ecommerce.application.dto.response;

import java.math.BigDecimal;

public record CartItemResponse(
        Long id,
        Long productId,
        String productName,
        int quantity,
        BigDecimal priceAtTimeOfAdd
) {
}
