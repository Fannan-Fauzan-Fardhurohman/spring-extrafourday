package com.dibimbing.extradayfour.model;

// asumsikan ini kelas adalah entity dari db

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Product {
  private Long id;
  private String name;
  private String category;
  private Double price;
  private Integer stock;
}
