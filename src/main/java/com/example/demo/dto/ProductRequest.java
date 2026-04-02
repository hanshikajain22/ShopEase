package com.example.demo.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@Data
@NoArgsConstructor
public class ProductRequest {
		@NotNull
		private String name;
		@Min(value = 0,message = "the prize can't be less than zero(0)")
		private Double price;
		private Long brandId;
}
