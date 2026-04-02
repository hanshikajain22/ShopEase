package com.example.demo.serviceimplProduct;

import java.util.List;

import com.example.demo.dto.ProductRequest;
import com.example.demo.dto.ProductResponse;
import com.example.demo.entities.Product;
import com.example.demo.rpo.BrandRepo;
import com.example.demo.rpo.ProductRepo;
import com.example.demo.services.ProductServices;

public class ProductServiceImpl implements ProductServices {

	ProductRepo productRepo;
	BrandRepo brandRepo;

	public ProductServiceImpl(ProductRepo productrepo, BrandRepo brandrepo) {
		this.productRepo = productRepo;
		this.brandRepo = brandRepo;
	}

	@Override
	public List<ProductResponse> getAllProducts() {
		List<Product> products = productRepo.findAll();
		return products.stream().map(this::mapToDto).toList();
	}

	@Override
	public List<ProductResponse> getProductFilterByPrice(Integer min, Integer max) {
		List<Product> products = productRepo.findByPriceBetween(min,max);
		return products.stream().map(this::mapToDto).toList();
	}

	@Override
	public ProductResponse getProductById(Long id) {
		// TODO Auto-generated method stub
		Product product = productRepo.findById(id)
				.orElseThrow(() -> new RuntimeException("Product with id " + id + "not Found!"));

		return mapToDto(product);
	}

//	@Override
//	public ProductResponse addProduct(ProductRequest product) {
//		//Product
//	}

	private ProductResponse mapToDto(Product product) {
		ProductResponse resDto = new ProductResponse();
		resDto.setId(product.getId());
		resDto.setName(product.getName());
		resDto.setPrice(product.getPrice());
		return resDto;
	}

	@Override
	public ProductResponse updateProduct(Long id, ProductRequest product) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public boolean deleteProduct(Long id) {
		// TODO Auto-generated method stub
		return false;
	}

}
