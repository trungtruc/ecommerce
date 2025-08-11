package com.ecommerce.domain.repository;

import com.ecommerce.domain.model.Cart;
import com.ecommerce.domain.model.OwnerType;
import com.ecommerce.domain.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface CartRepository extends JpaRepository<Cart, Long> {
    Optional<Cart> findByUser(User user);
    Optional<Cart> findByOwnerTypeAndOwnerId(OwnerType ownerType, Long ownerId);
    Optional<Cart> findByOwnerTypeAndGuestToken(OwnerType ownerType, String guestToken);
}
