
package com.e_com.e_com.app.service;

import com.e_com.e_com.app.dto.OrderResponseDto;
import com.e_com.e_com.app.dto.OrderItemDto;
import com.e_com.e_com.app.entity.*;
import com.e_com.e_com.app.repositories.*;
import com.e_com.e_com.app.exception.ResourceNotFoundException;
import com.e_com.e_com.app.exception.BadRequestException;

import lombok.RequiredArgsConstructor;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class OrderService {

    private final CartService cartService;
    private final UserRepository userRepository;
    private final OrderRepository orderRepository;

    @Transactional
    public OrderResponseDto createOrder(String userId) {

        // 1. Find user
        User user = userRepository.findById(Long.valueOf(userId))
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "User not found with ID: " + userId));

        // 2. Get cart items
        List<CartItem> cartItems = cartService.getCartItemsForOrder(userId);

        // 3. Check empty cart
        if (cartItems.isEmpty()) {
            throw new BadRequestException("Your cart is empty");
        }

        // 4. Calculate total price
        BigDecimal totalPrice = cartItems.stream()
                .map(CartItem::getPrice)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        // 5. Create order
        Order order = new Order();
        order.setUser(user);
        order.setStatus(OrderStatus.CONFIRMED);
        order.setTotalAmount(totalPrice);

        // 6. Create order items
        List<OrderItems> orderItems = cartItems.stream()
                .map(item -> new OrderItems(
                        null,
                        item.getProducts(),
                        item.getQuantity(),
                        item.getPrice(),
                        order
                ))
                .collect(Collectors.toList());

        // 7. Set items in order
        order.setItems(orderItems);

        // 8. Save order
        Order savedOrder = orderRepository.save(order);

        // 9. Clear cart
        cartService.clearCart(userId);

        // 10. Convert entity into DTO
        return mapToOrderResponseDto(savedOrder);
    }

    // Entity to DTO mapping
    private OrderResponseDto mapToOrderResponseDto(Order order) {

        OrderResponseDto dto = new OrderResponseDto();

        dto.setId(order.getId());
        dto.setTotalAmount(order.getTotalAmount());
        dto.setStatus(order.getStatus());
        dto.setCreatedAt(order.getCreatedAt());
        dto.setUpdatedAt(order.getUpdatedAt());

        List<OrderItemDto> items = order.getItems().stream()
                .map(item -> {

                    OrderItemDto itemDto = new OrderItemDto();

                    itemDto.setId(item.getId());
                    itemDto.setProductId(item.getProduct().getId());
                    itemDto.setProductName(item.getProduct().getName());
                    itemDto.setQuantity(item.getQuantity());
                    itemDto.setPrice(item.getPrice());

                    return itemDto;
                })
                .collect(Collectors.toList());

        dto.setItems(items);

        return dto;
    }
}
