package com.example.demo8_1.controller;

import com.example.demo8_1.model.Order;
import com.example.demo8_1.model.User;
import com.example.demo8_1.service.OrderService;
import com.example.demo8_1.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Optional;

@Controller
@RequestMapping("/orders")
public class OrderController {
    
    @Autowired
    private OrderService orderService;
    
    @Autowired
    private UserService userService;
    
    @GetMapping
    public String userOrders(Model model) {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        String username = auth.getName();
        Optional<User> user = userService.findByUsername(username);
        
        if (user.isPresent()) {
            List<Order> orders = orderService.findByUserId(user.get().getId());
            model.addAttribute("orders", orders);
        }
        
        return "orders/list";
    }
    
    @GetMapping("/{id}")
    public String viewOrder(@PathVariable Long id, Model model) {
        Optional<Order> order = orderService.findById(id);
        if (order.isPresent()) {
            // Проверка, что заказ принадлежит текущему пользователю или пользователь - админ
            Authentication auth = SecurityContextHolder.getContext().getAuthentication();
            String username = auth.getName();
            
            if (order.get().getUser().getUsername().equals(username) || 
                auth.getAuthorities().stream().anyMatch(a -> a.getAuthority().equals("ROLE_ADMIN"))) {
                model.addAttribute("order", order.get());
                return "orders/view";
            }
        }
        
        return "redirect:/orders";
    }
}