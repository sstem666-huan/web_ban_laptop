package com.laptopstore.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "products")
@Data
public class Product {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private Double price;
    private Integer quantity;
    private String image; // Tên file ảnh lưu trong thư mục static

    // Cấu hình phần cứng laptop
    private String cpu;
    private String ram;
    private String storage; // Ổ cứng (SSD)
    private String gpu;     // Card màn hình
    private String screen;  // Màn hình

    @Column(columnDefinition = "TEXT")
    private String description;

    // Thêm thuộc tính này vào class Product
@ManyToOne //quan hệ nhiều-một
@JoinColumn(name = "category_id") //tạo 1 khóa ngoài
private Category category;

// Thêm Getter và Setter cho category
public Category getCategory() { return category; }
public void setCategory(Category category) { this.category = category; }
}