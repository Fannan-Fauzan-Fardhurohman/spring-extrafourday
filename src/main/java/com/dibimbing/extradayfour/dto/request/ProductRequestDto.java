package com.dibimbing.extradayfour.dto.request;

import com.dibimbing.extradayfour.model.Product;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.validation.annotation.Validated;

// mereprensetasikan request body yang dikirim ooleh user ke dalam service kita
@Data
@NoArgsConstructor
@AllArgsConstructor
public class ProductRequestDto {
  private String name;
//  @NotBlank(message = "Category tidak boleh kosong")
  @Size(min = 3, max = 4, message = "Panjang nama harus antara 3 hingga 50 karakter")
  private String category;
  private Double price;
  private Integer stock;
}
