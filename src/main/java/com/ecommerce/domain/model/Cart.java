package com.ecommerce.domain.model;

import com.ecommerce.infrastructure.persistence.converter.ListStringJsonConverter;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.sql.Timestamp;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;

@Data
@Entity
@Table(name = "carts")
@Getter
@Setter
@NoArgsConstructor @AllArgsConstructor
@Builder
public class Cart {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Enumerated(EnumType.STRING)
    @Column(name = "owner_type", nullable = false, length = 16)
    private OwnerType ownerType;

    @Column(name = "owner_id")
    private Long ownerId;

    @Column(name = "guest_token")
    private String guestToken;

    @Column(name = "currency", nullable = false, length = 3)
    private String currency;

    @Column(name = "region", length = 8)
    private String region;

    @Version
    @Column(name = "version", nullable = false)
    private Long version;

    @Convert(converter = ListStringJsonConverter.class)
    @Column(name = "applied_promos", columnDefinition = "jsonb")
    private List<String> appliedPromotions;

    @CreationTimestamp
    @Column(name = "created_at", updatable = false)
    private Instant createdAt;

    @UpdateTimestamp
    @Column(name = "updated_at")
    private Instant updatedAt;

    @Column(name = "expires_at")
    private Instant expiresAt;

    @OneToMany(mappedBy = "cart", cascade = CascadeType.ALL, orphanRemoval = true)

    @Builder.Default
    private List<CartItem> items = new ArrayList<>();
}
