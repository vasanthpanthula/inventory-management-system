package com.project.inventory.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.project.inventory.model.Product;
import com.project.inventory.repo.ProductRepo;

@Service
public class ProductService {
	@Autowired
	private ProductRepo repo;
	
	public List<Product>getAllProducts(){
		return repo.findAll();		
	}
	 public void saveProduct(Product product) {
	        repo.save(product);
	    }
	 public Product getProductById(Long id) {
		    return repo.findById(id).get();
		}
	 public void deleteProduct(Long id) {
	        repo.deleteById(id);
	    }

}
