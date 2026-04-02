package com.example.demo.rpo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.entities.Brand;

public interface BrandRepo extends JpaRepository <Brand,Long> {

}
