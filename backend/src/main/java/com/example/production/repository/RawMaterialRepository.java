package com.example.production.repository;
import org.springframework.data.jpa.repository.JpaRepository;
import com.example.production.model.RawMaterial;
public interface RawMaterialRepository extends JpaRepository<RawMaterial, Long> {}