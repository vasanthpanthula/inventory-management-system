package com.project.inventory.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.project.inventory.model.Product;



public interface ProductRepo extends JpaRepository<Product, Long> {

}
