package com.laptopstore.entity;

import jakarta.persistence.*;
import java.util.List;

@Entity
@Table(name = "categories")
public class Category {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) //khóa chính tự tăng
    private Long id;

    private String name; // Tên hãng: Dell, Asus, MSI, Lenovo,...

    @OneToMany(mappedBy = "category") //1-nhiều FK ở product
    private List<Product> products;

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public List<Product> getProducts() { return products; }
    public void setProducts(List<Product> products) { this.products = products; }
}