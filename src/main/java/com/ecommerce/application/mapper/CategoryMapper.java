package com.ecommerce.application.mapper;

import com.ecommerce.application.dto.request.CategoryRequest;
import com.ecommerce.application.dto.response.CategoryResponse;
import com.ecommerce.domain.model.Category;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface CategoryMapper {
    Category toEntity(CategoryRequest request);
    CategoryResponse toResponse(Category category);
    Category updateEntity(CategoryRequest request, @MappingTarget Category category);
}
