package com.ecommerce.application.service;

import com.ecommerce.application.dto.request.ProductRequest;
import com.ecommerce.application.dto.response.ProductResponse;

import java.util.List;

public interface ProductService {
    List<ProductResponse> getAll();
    ProductResponse create(ProductRequest request);
}
