package com.tnsif.ShoppingMall.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.tnsif.ShoppingMall.Entity.Order;

public interface OrderRepository extends JpaRepository<Order, Long> {
}
