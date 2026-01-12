package com.Placement.demo.model;

import com.Placement.demo.DTO.ProductDTO;
import jakarta.persistence.*;

import java.util.Date;

@Entity
@Table (name = "products")
public class Product {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)

    private  int id;
    private  String name;
    private  String brand;
    private  String category;
    private  double price;

   // @Column(columnDefinition = "Text")

    private String description;
    private Date createdAt;

    public int getId() {
        return id;
    }

    public Product setId(int id) {
        this.id = id;
        return this;
    }

    public String getName() {
        return name;
    }

    public Product setName(String name) {
        this.name = name;
        return this;
    }

    public String getBrand() {
        return brand;
    }

    public Product setBrand(String brand) {
        this.brand = brand;
        return this;
    }

    public String getCategory() {
        return category;    
    }

    public Product setCategory(String category) {
        this.category = category;
        return this;
    }

    public double getPrice() {
        return price;
    }

    public Product setPrice(double price) {
        this.price = price;
        return this;
    }

    public String getDescription() {
        return description;
    }

    public Product setDescription(String description) {
        this.description = description;
        return this;
    }

    public Date getCreatedAt() {   
        return createdAt;
    }

    public Product setCreatedAt(Date createdAt) {
        this.createdAt = createdAt;
        return this;
    }



}
