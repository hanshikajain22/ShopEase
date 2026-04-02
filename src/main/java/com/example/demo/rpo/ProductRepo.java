package com.example.demo.rpo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.entities.Product;

public interface ProductRepo extends JpaRepository <Product,Long> {
	List<Product> findByPriceBetween(int first,int second);
}
