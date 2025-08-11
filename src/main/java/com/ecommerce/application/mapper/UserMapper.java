package com.ecommerce.application.mapper;

import com.ecommerce.application.dto.request.UserRequest;
import com.ecommerce.application.dto.response.UserResponse;
import com.ecommerce.domain.model.User;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface UserMapper {
    User toEntity(UserRequest request);
    UserResponse toResponse(User user);
}
