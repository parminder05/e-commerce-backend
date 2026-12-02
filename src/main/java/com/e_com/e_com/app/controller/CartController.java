
package com.e_com.e_com.app.controller;

import com.e_com.e_com.app.dto.CartItemRequestDto;
import com.e_com.e_com.app.dto.CartItemResponseDto;
import com.e_com.e_com.app.service.CartService;

import lombok.RequiredArgsConstructor;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/cart")
@RequiredArgsConstructor
public class CartController {

    private final CartService cartService;


    // 1. GET CART
    @GetMapping
    public ResponseEntity<List<CartItemResponseDto>> getCart(
            @RequestHeader("X-User-ID") String userId) {

        List<CartItemResponseDto> cart =
                cartService.getCart(userId);

        return ResponseEntity.ok(cart);
    }


    // 2. ADD TO CART
    @PostMapping
    public ResponseEntity<String> addToCart(
            @RequestHeader("X-User-ID") String userId,
            @RequestBody CartItemRequestDto request) {

        cartService.addToCart(userId, request);

        return ResponseEntity.status(HttpStatus.CREATED)
                .body("Product added to cart successfully");
    }


    // 3. DELETE ITEM FROM CART
    @DeleteMapping("/items/{productId}")
    public ResponseEntity<Void> removeFromCart(
            @RequestHeader("X-User-ID") String userId,
            @PathVariable Long productId) {

        cartService.deleteItemFromCart(userId, productId);

        return ResponseEntity.noContent().build();
    }
}
