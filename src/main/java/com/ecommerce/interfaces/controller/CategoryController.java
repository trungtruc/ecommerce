package com.ecommerce.interfaces.controller;

import com.ecommerce.application.dto.BaseResponse;
import com.ecommerce.application.dto.request.CategoryRequest;
import com.ecommerce.application.dto.response.CategoryResponse;
import com.ecommerce.application.service.CategoryService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.java.Log;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@PreAuthorize("hasRole('ADMIN')")
@RestController
@RequestMapping("/api/categories")
@RequiredArgsConstructor
public class CategoryController {
    private final CategoryService categoryService;

    @PostMapping
    public ResponseEntity<BaseResponse<CategoryResponse>> create(@Valid @RequestBody CategoryRequest request) {
        return ResponseEntity.ok(BaseResponse.success(categoryService.create(request)));
    }

    @PreAuthorize("permitAll()")
    @GetMapping
    public ResponseEntity<BaseResponse<List<CategoryResponse>>> getAll() {
        return ResponseEntity.ok(BaseResponse.success(categoryService.getAll()));
    }

    @PutMapping("/{id}")
    public ResponseEntity<BaseResponse<CategoryResponse>> update(@PathVariable Long id, @Valid @RequestBody CategoryRequest request) {
        return ResponseEntity.ok(BaseResponse.success(categoryService.update(id, request)));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<BaseResponse<Void>> delete(@PathVariable Long id) {
        categoryService.delete(id);
        return ResponseEntity.ok(BaseResponse.success());
    }

    @PatchMapping("/{id}/{active}")
    public ResponseEntity<BaseResponse<CategoryResponse>> toggleActive(@PathVariable Long id, @PathVariable boolean active) {
        return ResponseEntity.ok(BaseResponse.success(categoryService.toggleActive(id, active)));
    }
}
