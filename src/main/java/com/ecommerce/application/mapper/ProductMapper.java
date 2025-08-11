package com.ecommerce.application.mapper;

import com.ecommerce.application.dto.request.ProductRequest;
import com.ecommerce.application.dto.response.ProductResponse;
import com.ecommerce.domain.model.Product;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface ProductMapper {
    @Mapping(source = "category", target = "category")
    ProductResponse toResponse(Product product);
    @Mapping(source = "categoryId", target = "category.id")
    Product toEntity(ProductRequest request);
}
