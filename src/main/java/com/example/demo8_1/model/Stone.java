package com.example.demo8_1.model;

import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity
@Table(name = "stones")
public class Stone {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(unique = true, nullable = false)
    private String name;
    
    private String color;
    private Double hardness;
    
    @OneToMany(mappedBy = "stone")
    private List<ProductStone> productStones = new ArrayList<>();
    
    // Конструкторы, геттеры и сеттеры
    public Stone() {}
    
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    
    public String getColor() { return color; }
    public void setColor(String color) { this.color = color; }
    
    public Double getHardness() { return hardness; }
    public void setHardness(Double hardness) { this.hardness = hardness; }
    
    public List<ProductStone> getProductStones() { return productStones; }
    public void setProductStones(List<ProductStone> productStones) { this.productStones = productStones; }
}