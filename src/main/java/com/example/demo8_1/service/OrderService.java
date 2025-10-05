package com.example.demo8_1.service;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo8_1.model.Order;
import com.example.demo8_1.model.OrderItem;
import com.example.demo8_1.model.Product;
import com.example.demo8_1.repository.OrderRepository;
import com.example.demo8_1.repository.ProductRepository;

@Service
public class OrderService {
    
    @Autowired
    private OrderRepository orderRepository;
    
    @Autowired
    private ProductRepository productRepository;
    
    public List<Order> findAll() {
        return orderRepository.findAll();
    }
    
    public Optional<Order> findById(Long id) {
        return orderRepository.findById(id);
    }
    
    public List<Order> findByUserId(Long userId) {
        return orderRepository.findByUserId(userId);
    }
    
    public Order save(Order order) {
        return orderRepository.save(order);
    }
    
    public void deleteById(Long id) {
        orderRepository.deleteById(id);
    }
    
    public Order createOrder(Order order, List<OrderItem> items) {
        // Расчет общей суммы
        BigDecimal totalAmount = BigDecimal.ZERO;
        for (OrderItem item : items) {
            Product product = productRepository.findById(item.getProduct().getId())
                .orElseThrow(() -> new RuntimeException("Product not found"));
            item.setUnitPrice(product.getPrice());
            totalAmount = totalAmount.add(product.getPrice().multiply(BigDecimal.valueOf(item.getQuantity())));
        }
        
        order.setTotalAmount(totalAmount);
        order.setOrderItems(items);
        
        for (OrderItem item : items) {
            item.setOrder(order);
        }
        
        return orderRepository.save(order);
    }
    
    public Order updateOrderStatus(Long orderId, String status) {
        Order order = orderRepository.findById(orderId)
            .orElseThrow(() -> new RuntimeException("Order not found"));
        order.setStatus(status);
        return orderRepository.save(order);
    }
}