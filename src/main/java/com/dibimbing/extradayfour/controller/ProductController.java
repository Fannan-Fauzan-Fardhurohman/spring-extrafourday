package com.dibimbing.extradayfour.controller;

import com.dibimbing.extradayfour.constant.ApiPath;
import com.dibimbing.extradayfour.dto.request.ProductRequestDto;
import com.dibimbing.extradayfour.dto.response.ApiResponseDto;
import com.dibimbing.extradayfour.dto.response.ProductResponseDto;
import com.dibimbing.extradayfour.service.ProductService;
import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(ApiPath.PRODUCT_BASE)
public class ProductController {
  private static final Logger logger = LoggerFactory.getLogger(ProductController.class);

  private final ProductService productService;

  public ProductController(ProductService productService) {
    this.productService = productService;
  }

  @GetMapping
  public ResponseEntity<ApiResponseDto<List<ProductResponseDto>>> getAllProducts(
          @RequestParam(value = "category", required = false) String category
  ) {
    List<ProductResponseDto> result = productService.getAllProduct(category);
    return ResponseEntity
            .ok(ApiResponseDto.success(HttpStatus.OK.value(), "Berhasil mengambil data product.", result));
  }

  @PostMapping
  public ResponseEntity<ApiResponseDto<ProductResponseDto>> createProduct(
        @Valid @RequestBody ProductRequestDto dto
  ) {
    ProductResponseDto result = productService.createProduct(dto);
    return ResponseEntity
            .status(HttpStatus.CREATED)
            .body(ApiResponseDto.success(HttpStatus.OK.value(), "Berhasil mengambil data product.", result));
  }
}
