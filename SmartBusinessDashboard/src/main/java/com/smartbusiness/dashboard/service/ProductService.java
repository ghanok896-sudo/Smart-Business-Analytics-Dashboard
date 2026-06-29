package com.smartbusiness.dashboard.service;

import org.springframework.stereotype.Service;

import com.smartbusiness.dashboard.model.Product;

import com.smartbusiness.dashboard.repository.ProductRepository;

@Service
public class ProductService {
	private final ProductRepository repository;

	public ProductService(ProductRepository repository) {
		this.repository = repository;
	}

	public Product saveProduct(Product product) {
		return repository.save(product);
	}
}