package com.example.production.model;
import jakarta.persistence.*;

@Entity
public class ProductMaterial {
  @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  @ManyToOne
  private Product product;

  @ManyToOne
  private RawMaterial rawMaterial;

  private Double requiredQuantity;

  public ProductMaterial(){}

  public ProductMaterial(Product p, RawMaterial r, Double qty){
    this.product=p; this.rawMaterial=r; this.requiredQuantity=qty;
  }

  public RawMaterial getRawMaterial(){ return rawMaterial; }
  public Double getRequiredQuantity(){ return requiredQuantity; }
}