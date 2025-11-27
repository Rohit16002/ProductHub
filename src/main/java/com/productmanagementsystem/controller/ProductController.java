package com.productmanagementsystem.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.productmanagementsystem.entity.Product;
import com.productmanagementsystem.service.ProductService;
import com.productmanagementsystem.util.ResponseStructure;

@RestController
/**
 * Creating Rest api
 */
public class ProductController {
  
	@Autowired
	private ProductService service;
	
	@PostMapping("/save")
	public  ResponseEntity<ResponseStructure<Product>> create(@RequestBody Product p) {
		return service.addProduct(p);
	}

	
    // READ (Get by ID)
    @GetMapping("/{id}")
    public ResponseEntity<ResponseStructure<Product>> getById(@PathVariable int id) {
        return service.getProductById(id);
    }

    // READ (Get all)
    @GetMapping
    public ResponseEntity<ResponseStructure<List<Product>>> getAll() {
        return service.getAllProducts();
    }

    // UPDATE
    @PutMapping("/update/{id}")
    public ResponseEntity<ResponseStructure<Product>> update(@PathVariable int id, @RequestBody Product p) {
        return service.updateProduct(id, p);
    }

    // DELETE
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<ResponseStructure<String>> delete(@PathVariable int id) {
        return service.deleteProduct(id);
    }
}
