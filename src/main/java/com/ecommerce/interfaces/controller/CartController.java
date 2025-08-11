package com.ecommerce.interfaces.controller;

import com.ecommerce.application.dto.BaseResponse;
import com.ecommerce.application.dto.request.CartItemRequest;
import com.ecommerce.application.dto.response.CartItemResponse;
import com.ecommerce.application.service.CartService;
import jakarta.validation.Valid;
import jakarta.websocket.server.PathParam;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/cart")
@PreAuthorize("hasRole('USER')")
public class CartController {
    private final CartService cartService;

    @GetMapping
    public ResponseEntity<BaseResponse<List<CartItemResponse>>> getCart() {
        return ResponseEntity.ok(BaseResponse.success(cartService.getCartItems()));
    }

    @PostMapping("/items")
    public ResponseEntity<BaseResponse<String>> addItem(@RequestBody @Valid CartItemRequest request) {
        cartService.addItem(request);
        return ResponseEntity.ok(BaseResponse.success("Item added to cart"));
    }

    @PutMapping("/items/{id}")
    public ResponseEntity<BaseResponse<String>> updateItem(@PathVariable Long id,
                                                         @RequestParam int quantity) {
        cartService.updateItem(id, quantity);
        return ResponseEntity.ok(BaseResponse.success("Cart item updated"));
    }

    @DeleteMapping("/items/{id}")
    public ResponseEntity<BaseResponse<String>> removeItem(@PathVariable Long itemId) {
        cartService.removeItem(itemId);
        return ResponseEntity.ok(BaseResponse.success("Cart item removed"));
    }

    @DeleteMapping("/clear")
    public ResponseEntity<BaseResponse<String>> clearCart() {
        cartService.clearCart();
        return ResponseEntity.ok(BaseResponse.success("Cart cleared"));
    }
}
