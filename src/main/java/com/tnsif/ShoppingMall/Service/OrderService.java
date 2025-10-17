package com.tnsif.ShoppingMall.Service;

import com.tnsif.ShoppingMall.Entity.Order;
import com.tnsif.ShoppingMall.Repository.OrderRepository;
import com.tnsif.ShoppingMall.Exception.OrderNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class OrderService {

    @Autowired
    private OrderRepository orderRepository;

    public List<Order> getAllOrders() {
        return orderRepository.findAll();
    }

    public Optional<Order> getOrderById(Long id) {
        return orderRepository.findById(id);
    }

    public Order createOrder(Order order) {
        return orderRepository.save(order);
    }

    public Order updateOrder(Long id, Order orderDetails) {
        return orderRepository.findById(id).map(order -> {
            order.setCustomerId(orderDetails.getCustomerId());
            order.setShopOwnerId(orderDetails.getShopOwnerId());
            order.setAmount(orderDetails.getAmount());
            order.setStatus(orderDetails.getStatus());
            order.setOrderDate(orderDetails.getOrderDate());
            return orderRepository.save(order);
        }).orElseThrow(() -> new OrderNotFoundException("Order not found with id: " + id));
    }

    public void deleteOrder(Long id) {
        if (!orderRepository.existsById(id)) {
            throw new OrderNotFoundException("Order not found with id: " + id);
        }
        orderRepository.deleteById(id);
    }
}
