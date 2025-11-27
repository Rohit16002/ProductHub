package com.productmanagementsystem.service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.productmanagementsystem.dao.ProductDao;
import com.productmanagementsystem.entity.Product;
import com.productmanagementsystem.util.ResponseStructure;

@Service
public class ProductService {

	@Autowired
	private ProductDao dao;
	
	
	// CREATE
	public ResponseEntity<ResponseStructure<Product>> addProduct(Product p) {
		dao.addProduct(p);

		ResponseStructure<Product> rs = new ResponseStructure<>();
		rs.setData(p);
		rs.setMessage("Product Added Successfully");
		rs.setDate(LocalDateTime.now());
		rs.setStatusCode(HttpStatus.CREATED.value());

		return new ResponseEntity<>(rs, HttpStatus.CREATED);
	}
	
	
	// READ - Get Product By ID
	public ResponseEntity<ResponseStructure<Product>> getProductById(int id) {

		Optional<Product> op = dao.getProductById(id);

		ResponseStructure<Product> rs = new ResponseStructure<>();

		if (op.isPresent()) {
			rs.setData(op.get());
			rs.setMessage("Product Found");
			rs.setDate(LocalDateTime.now());
			rs.setStatusCode(HttpStatus.OK.value());

			return new ResponseEntity<>(rs, HttpStatus.OK);
		}

		rs.setData(null);
		rs.setMessage("Product Not Found");
		rs.setDate(LocalDateTime.now());
		rs.setStatusCode(HttpStatus.NOT_FOUND.value());

		return new ResponseEntity<>(rs, HttpStatus.NOT_FOUND);
	}
	
	
	// READ - Get All Products
	public ResponseEntity<ResponseStructure<List<Product>>> getAllProducts() {

		List<Product> list = dao.getAllProducts();

		ResponseStructure<List<Product>> rs = new ResponseStructure<>();
		rs.setData(list);
		rs.setMessage(list.isEmpty() ? "No Products Available" : "Products Retrieved");
		rs.setDate(LocalDateTime.now());
		rs.setStatusCode(HttpStatus.OK.value());

		return new ResponseEntity<>(rs, HttpStatus.OK);
	}
	
	
	
	// UPDATE
	public ResponseEntity<ResponseStructure<Product>> updateProduct(int id, Product p) {

		Optional<Product> op = dao.getProductById(id);

		ResponseStructure<Product> rs = new ResponseStructure<>();

		if (op.isPresent()) {
			p.setId(id);
			dao.updateProduct(p);

			rs.setData(p);
			rs.setMessage("Product Updated Successfully");
			rs.setDate(LocalDateTime.now());
			rs.setStatusCode(HttpStatus.OK.value());

			return new ResponseEntity<>(rs, HttpStatus.OK);
		}

		rs.setData(null);
		rs.setMessage("Product Not Found To Update");
		rs.setDate(LocalDateTime.now());
		rs.setStatusCode(HttpStatus.NOT_FOUND.value());

		return new ResponseEntity<>(rs, HttpStatus.NOT_FOUND);
	}
	
	
	
	// DELETE
	public ResponseEntity<ResponseStructure<String>> deleteProduct(int id) {

		Optional<Product> op = dao.getProductById(id);

		ResponseStructure<String> rs = new ResponseStructure<>();

		if (op.isPresent()) {
			dao.deleteProduct(id);

			rs.setData("Deleted Product with ID: " + id);
			rs.setMessage("Delete Successful");
			rs.setDate(LocalDateTime.now());
			rs.setStatusCode(HttpStatus.OK.value());

			return new ResponseEntity<>(rs, HttpStatus.OK);
		}

		rs.setData(null);
		rs.setMessage("Product Not Found To Delete");
		rs.setDate(LocalDateTime.now());
		rs.setStatusCode(HttpStatus.NOT_FOUND.value());

		return new ResponseEntity<>(rs, HttpStatus.NOT_FOUND);
	}
}
