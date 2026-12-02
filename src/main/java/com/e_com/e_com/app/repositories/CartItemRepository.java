package com.e_com.e_com.app.repositories;

import com.e_com.e_com.app.entity.CartItem;
import com.e_com.e_com.app.entity.Products;
import com.e_com.e_com.app.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CartItemRepository
        extends JpaRepository<CartItem, Long> {

    List<CartItem> findAllByUser(User user);

    CartItem findByUserAndProducts(User user, Products products);

    long deleteByUserAndProducts(User user, Products products);

    void deleteAllByUser(User user);
}