package com.example.demo8_1.model;

import jakarta.persistence.*;
import java.math.BigDecimal;

@Entity
@Table(name = "product_stones")
public class ProductStone {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @ManyToOne
    @JoinColumn(name = "product_id", nullable = false)
    private Product product;
    
    @ManyToOne
    @JoinColumn(name = "stone_id", nullable = false)
    private Stone stone;
    
    private Integer stoneCount = 1;
    private BigDecimal stoneSize;
    
    // Конструкторы, геттеры и сеттеры
    public ProductStone() {}
    
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    
    public Product getProduct() { return product; }
    public void setProduct(Product product) { this.product = product; }
    
    public Stone getStone() { return stone; }
    public void setStone(Stone stone) { this.stone = stone; }
    
    public Integer getStoneCount() { return stoneCount; }
    public void setStoneCount(Integer stoneCount) { this.stoneCount = stoneCount; }
    
    public BigDecimal getStoneSize() { return stoneSize; }
    public void setStoneSize(BigDecimal stoneSize) { this.stoneSize = stoneSize; }
}