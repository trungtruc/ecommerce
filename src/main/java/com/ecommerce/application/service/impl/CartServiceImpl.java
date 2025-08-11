package com.ecommerce.application.service.impl;

import com.ecommerce.application.dto.request.CartItemRequest;
import com.ecommerce.application.dto.response.CartItemResponse;
import com.ecommerce.application.mapper.CartItemMapper;
import com.ecommerce.application.service.CartService;
import com.ecommerce.domain.model.Cart;
import com.ecommerce.domain.model.CartItem;
import com.ecommerce.domain.model.Product;
import com.ecommerce.domain.model.User;
import com.ecommerce.domain.repository.CartItemRepository;
import com.ecommerce.domain.repository.CartRepository;
import com.ecommerce.domain.repository.ProductRepository;
import com.ecommerce.domain.repository.UserRepository;
import com.ecommerce.exception.ResourceNotFoundException;
import com.ecommerce.infrastructure.AuthenticationFacade;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class CartServiceImpl implements CartService {
    private final CartRepository cartRepository;
    private final CartItemRepository cartItemRepository;
    private final ProductRepository productRepository;
    private final UserRepository userRepository;
    private final CartItemMapper cartItemMapper;
    private final AuthenticationFacade authenticationFacade;

    @Override
    public List<CartItemResponse> getCartItems() {
        User user = authenticationFacade.getCurrentUser();
        Cart cart = getOrCreateCart(user);
        List<CartItem> items = cart.getItems();
        if(items == null) return new ArrayList<>();

        return cart.getItems().stream()
                .map(cartItemMapper::toResponse)
                .toList();
    }

    @Override
    public void addItem(CartItemRequest request) {
        User user = authenticationFacade.getCurrentUser();
        Cart cart = getOrCreateCart(user);

        Product product = productRepository.findById(request.productId())
                .orElseThrow(() -> new ResourceNotFoundException("Product not found"));
        if(request.quantity() <= 0 || request.quantity() > product.getQuantity()) {
            throw  new IllegalArgumentException("Invalid quantity");
        }
        CartItem cartItem = cartItemRepository.findByCartAndProduct(cart, product)
                .orElse(null);
        if(cartItem == null) {
            cartItem = new CartItem();
            cartItem.setCart(cart);
            cartItem.setProduct(product);
            cartItem.setQuantity(request.quantity());
            cartItem.setPriceAtTimeOfAdd(product.getPrice());
        } else {
            cartItem.setQuantity(cartItem.getQuantity() + request.quantity());
        }

        cartItemRepository.save(cartItem);
    }

    @Override
    public void updateItem(Long itemId, int quantity) {
        if(quantity <= 0) throw new IllegalArgumentException("Quantity must be positive");

        CartItem cartItem = cartItemRepository.findById(itemId)
                .orElseThrow(() -> new ResourceNotFoundException("Item not found"));
        if (quantity > cartItem.getProduct().getQuantity()) throw new IllegalArgumentException("Exceeds available stock");

        cartItem.setQuantity(quantity);
        cartItemRepository.save(cartItem);
    }

    @Override
    public void removeItem(Long itemId) {
        cartItemRepository.deleteById(itemId);
    }

    @Override
    public void clearCart() {
        User user = authenticationFacade.getCurrentUser();
        Cart cart = cartRepository.findByUser(user)
                .orElseThrow(() -> new ResourceNotFoundException("Cart not found"));
        cart.getItems().clear();
        cartRepository.save(cart);
    }

    private Cart getOrCreateCart(User user) {
        return cartRepository.findByUser(user)
                .orElseGet(() -> {
                    Cart newCart = new Cart();
                    newCart.setUser(user);
                    return cartRepository.save(newCart);
                });
    }
}
