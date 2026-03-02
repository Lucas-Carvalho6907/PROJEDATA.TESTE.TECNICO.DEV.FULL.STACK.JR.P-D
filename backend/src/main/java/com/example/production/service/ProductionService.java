package com.example.production.service;
import org.springframework.stereotype.Service;
import lombok.RequiredArgsConstructor;
import java.util.*;
import com.example.production.repository.*;
import com.example.production.model.*;

@Service
@RequiredArgsConstructor
public class ProductionService {

  private final ProductRepository productRepository;
  private final RawMaterialRepository rawMaterialRepository;

  public Map<String,Object> optimize(){

    List<Product> products = productRepository.findAll();
    List<RawMaterial> materials = rawMaterialRepository.findAll();

    Map<Long,Double> stock = new HashMap<>();
    for(RawMaterial r: materials){
      stock.put(r.getId(), r.getQuantity());
    }

    // Sort by PROFIT PER TOTAL MATERIAL CONSUMPTION (better heuristic)
    products.sort((a,b)->{
      double ratioA = a.getPrice()/ totalMaterial(a);
      double ratioB = b.getPrice()/ totalMaterial(b);
      return Double.compare(ratioB, ratioA);
    });

    Map<String,Integer> plan = new HashMap<>();
    double total=0;

    for(Product p: products){
      int maxUnits=Integer.MAX_VALUE;

      for(ProductMaterial pm: p.getMaterials()){
        double available = stock.get(pm.getRawMaterial().getId());
        int possible=(int)(available/pm.getRequiredQuantity());
        maxUnits=Math.min(maxUnits, possible);
      }

      if(maxUnits>0 && maxUnits!=Integer.MAX_VALUE){
        plan.put(p.getName(), maxUnits);
        total+=maxUnits*p.getPrice();

        for(ProductMaterial pm: p.getMaterials()){
          Long id=pm.getRawMaterial().getId();
          stock.put(id, stock.get(id)-maxUnits*pm.getRequiredQuantity());
        }
      }
    }

    Map<String,Object> result=new HashMap<>();
    result.put("plan", plan);
    result.put("totalValue", total);
    return result;
  }

  private double totalMaterial(Product p){
    return p.getMaterials().stream()
      .mapToDouble(ProductMaterial::getRequiredQuantity)
      .sum();
  }
}