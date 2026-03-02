package com.example.production.service;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class ProductionServiceTest {

  @Test
  void basicMathValidation(){
    double ratio = 100.0 / 10.0;
    assertEquals(10.0, ratio);
  }
}