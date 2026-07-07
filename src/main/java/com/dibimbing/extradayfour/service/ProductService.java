package com.dibimbing.extradayfour.service;


import com.dibimbing.extradayfour.dto.request.ProductRequestDto;
import com.dibimbing.extradayfour.dto.response.ProductResponseDto;

import java.util.List;

// kontrak crud
public interface ProductService {

  List<ProductResponseDto> getAllProduct(String category);
  ProductResponseDto getProductById(Long id);
  ProductResponseDto createProduct(ProductRequestDto dto);
  ProductResponseDto updateProduct(Long id, ProductRequestDto dto);
  ProductResponseDto patchProduct(Long id, ProductRequestDto dto);
  void deleteProduct(Long id);
}
