package com.Placement.demo.Controller;

import com.Placement.demo.DTO.ProductDTO;
import com.Placement.demo.Service.ProductRepository;
import com.Placement.demo.model.Product;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;

@Controller
@RequestMapping("/Products")
public class ProductsController {

    @Autowired
    private ProductRepository repo;
    

    // to fetch data from db            

    @GetMapping({"","/"})
    public String ShowProductList(Model model){
        List<Product> products =repo.findAll();
        model.addAttribute("products", products);
        return "products/index.html";
    }
    @GetMapping("/create")
    public String showCreatePage(Model model) {
        ProductDTO productDTO = new ProductDTO();
        model.addAttribute("productDTO",productDTO);
        return "products/createProduct";
    }
}
