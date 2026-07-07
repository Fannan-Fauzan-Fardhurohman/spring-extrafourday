package com.dibimbing.extradayfour.dto.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ProductResponseDto {
  private Long id;
  private String name;
  private String category;
  private Double price;
  private Integer stock;
}
