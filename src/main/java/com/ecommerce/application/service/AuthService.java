package com.ecommerce.application.service;

import com.ecommerce.application.dto.request.AuthRequest;
import com.ecommerce.application.dto.request.RegisterRequest;

public interface AuthService {
    void register(RegisterRequest request);
    String login(AuthRequest request);
}
