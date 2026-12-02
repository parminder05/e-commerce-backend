
package com.e_com.e_com.app.service;

import com.e_com.e_com.app.dto.CartItemRequestDto;
import com.e_com.e_com.app.dto.CartItemResponseDto;

import com.e_com.e_com.app.entity.CartItem;
import com.e_com.e_com.app.entity.Products;
import com.e_com.e_com.app.entity.User;

import com.e_com.e_com.app.repositories.CartItemRepository;
import com.e_com.e_com.app.repositories.ProductsRepository;
import com.e_com.e_com.app.repositories.UserRepository;

import com.e_com.e_com.app.exception.ResourceNotFoundException;
import com.e_com.e_com.app.exception.BadRequestException;

import lombok.RequiredArgsConstructor;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class CartService {

    private final ProductsRepository productsRepository;
    private final CartItemRepository cartItemRepository;
    private final UserRepository userRepository;


    // 1. GET CART - Return cart response DTOs
    public List<CartItemResponseDto> getCart(String userId) {

        User user = userRepository.findById(Long.valueOf(userId))
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "User not found with ID: " + userId));

        List<CartItem> cartItems =
                cartItemRepository.findAllByUser(user);

        return cartItems.stream()
                .map(item -> {

                    CartItemResponseDto dto =
                            new CartItemResponseDto();

                    Products product = item.getProducts();

                    dto.setProductId(product.getId());
                    dto.setProductName(product.getName());
                    dto.setQuantity(item.getQuantity());

                    dto.setUnitPrice(product.getPrice());
                    dto.setTotalPrice(item.getPrice());

                    return dto;
                })
                .toList();
    }


    // 2. GET CART ITEMS - Used internally for order creation
    public List<CartItem> getCartItemsForOrder(String userId) {

        User user = userRepository.findById(Long.valueOf(userId))
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "User not found with ID: " + userId));

        return cartItemRepository.findAllByUser(user);
    }


    // 3. ADD PRODUCT TO CART
    public Boolean addToCart(
            String userId,
            CartItemRequestDto request) {

        // Find user
        User user = userRepository.findById(Long.valueOf(userId))
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "User not found with ID: " + userId));

        // Validate quantity
        if (request.getQuantity() == null ||
                request.getQuantity() <= 0) {

            throw new BadRequestException(
                    "Quantity must be greater than zero");
        }

        // Find product
        Products product = productsRepository
                .findById(request.getProductId())
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Product not found with ID: "
                                        + request.getProductId()));

        // Check active product
        if (!Boolean.TRUE.equals(product.getActive())) {
            throw new BadRequestException(
                    "This product is currently unavailable");
        }

        // Check stock
        if (product.getQuantity() == null ||
                product.getQuantity() < request.getQuantity()) {

            throw new BadRequestException(
                    "Insufficient product stock");
        }

        // Check existing cart item
        CartItem existingCartItem =
                cartItemRepository.findByUserAndProducts(
                        user, product);

        int updatedQuantity;

        if (existingCartItem != null) {

            updatedQuantity =
                    existingCartItem.getQuantity()
                            + request.getQuantity();

            // Check combined quantity
            if (updatedQuantity > product.getQuantity()) {
                throw new BadRequestException(
                        "Requested quantity exceeds available stock");
            }

            existingCartItem.setQuantity(updatedQuantity);

            existingCartItem.setPrice(
                    product.getPrice().multiply(
                            BigDecimal.valueOf(updatedQuantity)
                    )
            );

            cartItemRepository.save(existingCartItem);

        } else {

            CartItem cartItem = new CartItem();

            cartItem.setUser(user);
            cartItem.setProducts(product);
            cartItem.setQuantity(request.getQuantity());

            cartItem.setPrice(
                    product.getPrice().multiply(
                            BigDecimal.valueOf(request.getQuantity())
                    )
            );

            cartItemRepository.save(cartItem);
        }

        return true;
    }


    // 4. DELETE PRODUCT FROM CART
    public boolean deleteItemFromCart(
            String userId,
            Long productId) {

        User user = userRepository.findById(Long.valueOf(userId))
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "User not found with ID: " + userId));

        Products product = productsRepository.findById(productId)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Product not found with ID: " + productId));

        long deletedCount =
                cartItemRepository.deleteByUserAndProducts(
                        user, product);

        if (deletedCount == 0) {
            throw new ResourceNotFoundException(
                    "Product not found in this user's cart");
        }

        return true;
    }


    // 5. CLEAR CART - Used after successful order creation
    public void clearCart(String userId) {

        User user = userRepository.findById(Long.valueOf(userId))
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "User not found with ID: " + userId));

        cartItemRepository.deleteAllByUser(user);
    }
}
