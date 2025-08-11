package com.ecommerce.application.service;

import com.ecommerce.application.dto.request.CartItemRequest;
import com.ecommerce.application.dto.response.CartItemResponse;

import java.util.List;

public interface CartService {
    List<CartItemResponse> getCartItems();
    void addItem(CartItemRequest request);
    void updateItem(Long id, int quantity);
    void removeItem(Long itemId);
    void clearCart();
}
