package com.Placement.demo.Service;

import com.Placement.demo.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product ,Integer> {
}
