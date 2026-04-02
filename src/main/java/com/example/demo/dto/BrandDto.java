package com.example.demo.dto;

import jakarta.validation.constraints.NotNull;
import lombok.Data;



@Data

public class BrandDto {
	private Long id;
	@NotNull(message = "Name can't be null ")
	private String name;
	
}
