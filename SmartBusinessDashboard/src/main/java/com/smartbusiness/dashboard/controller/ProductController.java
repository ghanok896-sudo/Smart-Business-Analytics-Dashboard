package com.smartbusiness.dashboard.controller;

import org.springframework.web.bind.annotation.*;

import com.smartbusiness.dashboard.model.Product;

import com.smartbusiness.dashboard.service.ProductService;

@RestController
@RequestMapping("/api/products")
public class ProductController {
	private final ProductService service;

	public ProductController(ProductService service) {
		this.service = service;
	}

	@PostMapping
	public Product addProduct(@RequestBody Product product) {
		return service.saveProduct(product);
	}
}