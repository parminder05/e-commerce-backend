
package com.e_com.e_com.app.repositories;

import com.e_com.e_com.app.entity.Order;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderRepository extends JpaRepository<Order, Long> {
}
