package com.ecommerce.application.mapper;

import com.ecommerce.application.dto.response.CartItemResponse;
import com.ecommerce.domain.model.CartItem;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface CartItemMapper {
    @Mapping(source = "product.id", target = "productId")
    @Mapping(source = "product.name", target = "productName")
    CartItemResponse toResponse(CartItem item);
}
