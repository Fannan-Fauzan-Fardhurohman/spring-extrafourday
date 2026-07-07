package com.dibimbing.extradayfour.service;

import com.dibimbing.extradayfour.dto.request.ProductRequestDto;
import com.dibimbing.extradayfour.dto.response.ProductResponseDto;
import com.dibimbing.extradayfour.exception.DuplicateResourceException;
import com.dibimbing.extradayfour.exception.InvalidRequestException;
import com.dibimbing.extradayfour.exception.ResourceNotFoundException;
import com.dibimbing.extradayfour.model.Product;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;
import java.util.stream.Collectors;

@Service // nandain ke si spring bahwa dia adalah class service...
public class ProductServiceImpl implements ProductService {
  private static final Logger logger = LoggerFactory.getLogger(ProductServiceImpl.class);

  private static final int MAX_NAME_LENGTH = 100;
  private static final double MAX_PRICE = 1_000_000_000.0;
  private static final int MAX_STOCK = 10_000;

  // database in memory
  private final List<Product> productsList = new ArrayList<>();

  // auto increhemt id generator thread safe
  private final AtomicLong idSequence = new AtomicLong(1);

  // seed data
  public ProductServiceImpl(){
    logger.debug("Seeding initial product data");
    productsList.add(new Product(idSequence.getAndIncrement(), "Laptop", "Electronics", 25_000_000.0, 10));
    productsList.add(new Product(idSequence.getAndIncrement(), "Mechanical Keyboard", "Accessories", 1_500_000.0, 10));
    productsList.add(new Product(idSequence.getAndIncrement(), "Monitor 4K LG", "Electronics", 3_000_000.0, 10));
    logger.info("Initial product data seeded: {} products", productsList.size());
    logger.debug("data seed: {}", productsList);
  }

  @Override
  public List<ProductResponseDto> getAllProduct(String category) {
    if(category != null && !category.isBlank()){
      List<ProductResponseDto> filteredData = productsList.stream().filter(productLambda -> productLambda.getCategory().equalsIgnoreCase(category))
              .map(this::toDto)
              .toList();
      if(filteredData.isEmpty()){
        logger.warn("Tidak ada product dengan category='{}', cek apakah penulisan anda benar ", category);
      }
      return filteredData;
    }
    List<ProductResponseDto> result = productsList.stream().map(this::toDto)
            .toList();
    logger.info("mengambil semua data. Total: {} product", result.size());
    return result;
  }

  @Override
  public ProductResponseDto getProductById(Long id) {
    return null;
  }

  @Override
  public ProductResponseDto createProduct(ProductRequestDto dto) {
    validateRequiredField(dto); // --> bakalan error 400


    checkDuplicateName(dto.getName(), null); // --> bakalan error 409
    Product product = new Product(
            idSequence.getAndIncrement(),
            dto.getName(),
            dto.getCategory(),
            dto.getPrice(),
            dto.getStock()
    );
    productsList.add(product);
    return toDto(product);
  }

  @Override
  public ProductResponseDto updateProduct(Long id, ProductRequestDto dto) {
    return null;
  }

  @Override
  public ProductResponseDto patchProduct(Long id, ProductRequestDto dto) {
    return null;
  }

  @Override
  public void deleteProduct(Long id) {
    if(id == null){
      throw new ResourceNotFoundException("id","id tidak valid");
    }
    if(idSequence.get() > MAX_NAME_LENGTH){
      throw new ResourceNotFoundException("id","id tidak valid");
    }
  }

  private ProductResponseDto toDto(Product product) {
    logger.debug("Converting Product to ProductResponseDto: {}", product);
    return ProductResponseDto.builder()
            .id(product.getId())
            .name(product.getName())
            .price(product.getPrice())
            .stock(product.getStock())
            .category(product.getCategory())
            .build();
  }

  private void checkDuplicateName(String name, Long excludeId) {
      boolean isDuplicate = productsList.stream()
              .filter(product -> excludeId == null || !product.getId().equals(excludeId))
              .anyMatch(product -> product.getName().equalsIgnoreCase(name));
      if(isDuplicate){
        logger.debug("duplicate product name: {}", name);
        throw new DuplicateResourceException("Product", "name", name);
      }
  }

  private void validateRequiredField(ProductRequestDto dto) {
    logger.debug("Validating required fields for ProductRequestDto: {}", dto);
    if(dto.getName() == null || dto.getName().isBlank()){
      logger.debug("validation gagal: field name kosong/null");
      throw new InvalidRequestException("name","tidak boleh kosong");
    }
  }
}
