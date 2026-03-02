package com.example.production.repository;
import org.springframework.data.jpa.repository.JpaRepository;
import com.example.production.model.Product;
public interface ProductRepository extends JpaRepository<Product, Long> {}