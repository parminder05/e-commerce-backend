package com.e_com.e_com.app.controller;

import com.e_com.e_com.app.dto.ProductRequestDto;
import com.e_com.e_com.app.dto.ProductResponseDto;
import com.e_com.e_com.app.service.ProductsService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/products")
public class ProductController {

    private final ProductsService productsService;

    ProductController(ProductsService productService){
        this.productsService=productService;
    }

    @GetMapping
    public ResponseEntity<List<ProductResponseDto>> getAllProducts(){
        return ResponseEntity.ok(productsService.getProducts());
    }

    @GetMapping("/search")
    public ResponseEntity<List<ProductResponseDto>>searchProducts(
            @RequestParam String keyword){
        return ResponseEntity.ok(productsService.searchProducts(keyword));

    }


    @PostMapping
    public ResponseEntity<ProductResponseDto>createProduct(
                              @RequestBody ProductRequestDto productRequest){
        return new ResponseEntity<ProductResponseDto>(productsService.createProduct(productRequest),
                HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ProductResponseDto>updateProduct(
            @PathVariable Long id,
            @RequestBody ProductRequestDto productRequest){
        return productsService.updateProduct(id, productRequest)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }


    @DeleteMapping("/{id}")
    public ResponseEntity<Void>deleteProduct(
            @PathVariable Long id){
        boolean deleted = productsService.deleteProduct(id);
        return deleted ? ResponseEntity.noContent().build(): ResponseEntity.notFound().build();

    }
}
