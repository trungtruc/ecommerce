package com.ecommerce.interfaces.controller;

import com.ecommerce.application.dto.BaseResponse;
import com.ecommerce.application.dto.request.AuthRequest;
import com.ecommerce.application.dto.request.RegisterRequest;
import com.ecommerce.application.dto.response.AuthResponse;
import com.ecommerce.application.service.AuthService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {
    private final AuthService authService;

    @PostMapping("register")
    public ResponseEntity<BaseResponse<Void>> register(@RequestBody @Valid RegisterRequest request) {
        authService.register(request);
        return ResponseEntity.ok(BaseResponse.success(null));
    }

    @PostMapping("login")
    public ResponseEntity<BaseResponse<AuthResponse>> login(@RequestBody @Valid AuthRequest request) {
        String token = authService.login(request);
        return ResponseEntity.ok(BaseResponse.success(AuthResponse.builder().token(token).build()));
    }
}
