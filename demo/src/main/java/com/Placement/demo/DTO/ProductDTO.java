package com.Placement.demo.DTO;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Size;

import java.util.Date;

public class ProductDTO {


        @NotEmpty(message = "The name is required")
        private String name;

        @NotEmpty(message = "The brand is required")
        private String brand;

        @NotEmpty(message = "The name is required")
        private String category;

        @Min(0)
        private double price;

        @Size(min = 10, message = "The description should be at least 10 characters")
        @Size(max = 2000, message = "The description cannot exceed 2000 characters")
        private String description;
       private Date createdAt;

    public String getName() {
        return name;
    }

    public ProductDTO setName(String name) {
        this.name = name;
        return this;
    }

    public String getBrand() {
        return brand;
    }

    public ProductDTO setBrand(String brand) {
        this.brand = brand;
        return this;
    }

    public String getCategory() {
        return category;
    }

    public ProductDTO setCategory(String category) {
        this.category = category;
        return this;
    }

    public double getPrice() {
        return price;
    }

    public ProductDTO setPrice(double price) {
        this.price = price;
        return this;
    }

    public String getDescription() {
        return description;
    }

    public ProductDTO setDescription(String description) {
        this.description = description;
        return this;
    }
}


