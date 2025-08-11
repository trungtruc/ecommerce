package com.ecommerce.interfaces.controller;

import com.ecommerce.application.dto.BaseResponse;
import com.ecommerce.application.dto.request.ProductRequest;
import com.ecommerce.application.dto.response.ProductResponse;
import com.ecommerce.application.service.ProductService;
import jakarta.annotation.security.PermitAll;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/products")
@RequiredArgsConstructor
public class ProductController {
    private final ProductService productService;

    @GetMapping
    @PreAuthorize("permitAll()")
    public ResponseEntity<BaseResponse<List<ProductResponse>>> getAll() {
        return ResponseEntity.ok(BaseResponse.success(productService.getAll()));
    }

    @PostMapping
    @PreAuthorize("hasRole('ROLE_ADMIN')")
    public ResponseEntity<BaseResponse<ProductResponse>> create(@RequestBody @Valid ProductRequest request) {
        return ResponseEntity.ok(BaseResponse.success(productService.create(request)));
    }

}
