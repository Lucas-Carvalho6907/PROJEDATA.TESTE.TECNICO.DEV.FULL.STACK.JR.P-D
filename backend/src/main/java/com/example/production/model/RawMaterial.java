package com.example.production.model;
import jakarta.persistence.*;

@Entity
public class RawMaterial {
  @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;
  private String code;
  private String name;
  private Double quantity;

  public RawMaterial() {}
  public RawMaterial(String code, String name, Double quantity){
    this.code = code; this.name = name; this.quantity = quantity;
  }

  public Long getId(){ return id; }
  public String getCode(){ return code; }
  public String getName(){ return name; }
  public Double getQuantity(){ return quantity; }
  public void setQuantity(Double quantity){ this.quantity = quantity; }
}