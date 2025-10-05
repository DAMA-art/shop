package com.example.demo8_1.controller;

import com.example.demo8_1.model.Product;
import com.example.demo8_1.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import java.util.List;

@Controller
public class HomeController {
    
    @Autowired
    private ProductService productService;
    
    @GetMapping("/")
    public String home(Model model) {
        List<Product> featuredProducts = productService.findAvailableProducts();
        if (featuredProducts.size() > 6) {
            featuredProducts = featuredProducts.subList(0, 6);
        }
        model.addAttribute("featuredProducts", featuredProducts);
        return "home";
    }
    
    @GetMapping("/catalog")
    public String catalog(Model model) {
        List<Product> products = productService.findAvailableProducts();
        model.addAttribute("products", products);
        return "catalog";
    }
}