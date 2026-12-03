package com.app.ecom.service;

import java.util.Optional;

import org.springframework.stereotype.Service;

import com.app.ecom.dto.ProductRequest;
import com.app.ecom.dto.ProductResponse;
import com.app.ecom.model.Product;
import com.app.ecom.repository.ProductRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ProductService {

	private final ProductRepository productRepository;
	
	public ProductResponse createProduct(ProductRequest productRequest) {
		// Implement the logic to save the product to the database
		// For example, you can use a ProductRepository to save the product
	 // Replace with actual saved product
		Product product=new Product();
		updateProductFromRequest(product, productRequest);
		Product savedProduct = productRepository.save(product);
		return mapToProductResponse(savedProduct);
	}

	
	private ProductResponse mapToProductResponse(Product savedProduct) {
		// TODO Auto-generated method stub
		ProductResponse response=new ProductResponse();
		response.setId(savedProduct.getId());
		response.setName(savedProduct.getName());
		response.setDescription(savedProduct.getDescription());
		response.setPrice(savedProduct.getPrice());
		response.setStockQuantity(savedProduct.getStockQuantity());
		response.setCategory(savedProduct.getCategory());
		response.setImageUrl(savedProduct.getImageUrl());
		response.setActive(savedProduct.getActive());
		return response;
		
	}
	
	
	private void updateProductFromRequest(Product product, ProductRequest productRequest) {
		// TODO Auto-generated method stub
		product.setName(productRequest.getName());
		product.setDescription(productRequest.getDescription());
		product.setPrice(productRequest.getPrice());
		product.setStockQuantity(productRequest.getStockQuantity());
		product.setCategory(productRequest.getCategory());
		product.setImageUrl(productRequest.getImageUrl());

		
	}


	public Optional<ProductResponse> updateProduct(Long id, ProductRequest productRequest) {
		return productRepository.findById(id)
		.map(existingProduct -> {
            updateProductFromRequest(existingProduct, productRequest);
            Product savedProduct = productRepository.save(existingProduct);
            return mapToProductResponse(savedProduct);
           });
}
}