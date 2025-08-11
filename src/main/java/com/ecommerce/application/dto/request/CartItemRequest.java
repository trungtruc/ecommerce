package com.ecommerce.application.dto.request;

public record CartItemRequest (
        Long productId,
        int quantity
){}
