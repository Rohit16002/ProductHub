package com.productmanagementsystem.dao;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.productmanagementsystem.entity.Product;
import com.productmanagementsystem.repo.ProductJpaRepository;

@Repository
public class ProductDao {

	@Autowired
	private ProductJpaRepository jpaRepository;
	
	
	// CREATE
	public Product addProduct(Product p) {
		return jpaRepository.save(p);
	}
	
	
	// READ - Get Product by ID
	public Optional<Product> getProductById(int id) {
		return jpaRepository.findById(id);
	}
	
	
	// READ - Get All Products
	public List<Product> getAllProducts() {
		return jpaRepository.findAll();
	}
	
	
	// UPDATE
	public Product updateProduct(Product p) {
		return jpaRepository.save(p);
	}
	
	
	// DELETE
	public void deleteProduct(int id) {
		jpaRepository.deleteById(id);
	}
}
