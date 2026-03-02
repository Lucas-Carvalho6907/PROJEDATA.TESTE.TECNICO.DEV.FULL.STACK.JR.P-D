package com.example.production.model;
import jakarta.persistence.*;
import java.util.*;

@Entity
public class Product {
  @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;
  private String code;
  private String name;
  private Double price;

  @OneToMany(mappedBy="product", cascade=CascadeType.ALL, orphanRemoval=true)
  private List<ProductMaterial> materials = new ArrayList<>();

  public Product(){}
  public Product(String code,String name,Double price){
    this.code=code; this.name=name; this.price=price;
  }

  public Long getId(){ return id; }
  public String getCode(){ return code; }
  public String getName(){ return name; }
  public Double getPrice(){ return price; }
  public List<ProductMaterial> getMaterials(){ return materials; }
}