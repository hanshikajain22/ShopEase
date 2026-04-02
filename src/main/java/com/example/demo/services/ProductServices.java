package com.example.demo.services;

import java.util.List;

import com.example.demo.dto.ProductRequest;
import com.example.demo.dto.ProductResponse;

public interface ProductServices {
	List<ProductResponse> getAllProducts();
	List<ProductResponse> getProductFilterByPrice(Integer min,Integer max);
	ProductResponse getProductById(Long id);
	ProductResponse addProduct(ProductRequest product);
	ProductResponse updateProduct(Long id, ProductRequest product);
    boolean deleteProduct(Long id);
}
