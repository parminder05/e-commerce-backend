package com.e_com.e_com.app.service;

import com.e_com.e_com.app.dto.ProductRequestDto;
import com.e_com.e_com.app.dto.ProductResponseDto;
import com.e_com.e_com.app.entity.Products;
import com.e_com.e_com.app.repositories.ProductsRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service

public class ProductsService {

    public final ProductsRepository productsRepository;

    ProductsService(ProductsRepository productsRepository){
        this.productsRepository = productsRepository;
    }

    public ProductResponseDto createProduct(ProductRequestDto productRequest) {
        Products product = new Products();
        updateProductFromRequest(product, productRequest);
        Products saveProduct = productsRepository.save(product);
        return mapToProductResponse(saveProduct);
    }

    private ProductResponseDto mapToProductResponse(Products saveProduct) {
        ProductResponseDto response= new ProductResponseDto();
        response.setId(saveProduct.getId());
        response.setName(saveProduct.getName());
        response.setIsActive(saveProduct.getActive());
        response.setCategory(saveProduct.getCategory());
        response.setDescription(saveProduct.getDescription());
        response.setPrice(saveProduct.getPrice());
        response.setImageUrl(saveProduct.getImageUrl());
        response.setQuantity(saveProduct.getQuantity());
        return response;
    }

    private void updateProductFromRequest(Products product, ProductRequestDto productRequest) {
        product.setName(productRequest.getName());
        product.setCategory(productRequest.getCategory());
        product.setDescription(productRequest.getDescription());
        product.setPrice(productRequest.getPrice());
        product.setImageUrl(productRequest.getImageUrl());
        product.setQuantity(productRequest.getQuantity());
    }

    public Optional<ProductResponseDto> updateProduct(Long id, ProductRequestDto productRequest) {
        return productsRepository.findById(id)
                .map(existingProduct->{
                    updateProductFromRequest(existingProduct, productRequest);
                    Products savedProduct = productsRepository.save(existingProduct);
                    return mapToProductResponse(savedProduct);
                });
    }

    public List<ProductResponseDto> getProducts() {
        return productsRepository.findByActiveTrue().stream()
                .map(this::mapToProductResponse)
                .collect(Collectors.toList());
    }

    public boolean deleteProduct(Long id) {
        return productsRepository.findById(id).map(product -> {
            product.setActive(false);
            productsRepository.save(product);
            return true;
        }).orElse(false);
    }


    public List<ProductResponseDto> searchProducts(String keyword) {
        return productsRepository.searchProducts(keyword).stream()
                .map(this::mapToProductResponse)
                .collect(Collectors.toList());
    }
}
