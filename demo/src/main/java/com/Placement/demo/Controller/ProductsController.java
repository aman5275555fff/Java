package com.Placement.demo.Controller;
import com.Placement.demo.DTO.ProductDTO;
import com.Placement.demo.Service.ProductRepository;
import com.Placement.demo.model.Product;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/products")
public class ProductsController {

    @Autowired
    private ProductRepository repo;


    // to fetch data from db            

    @GetMapping({"", "/"})
    public String ShowProductList(Model model) {
        List<Product> products = repo.findAll();
        model.addAttribute("templates/products", products);
        return "/products/index";
    }

    @GetMapping("/create")
    public String showCreatePage(Model model) {
        ProductDTO productDTO = new ProductDTO();
        model.addAttribute("productDTO", productDTO);
        return "products/createProduct";
    }


    @PostMapping("/create")
    public  String createProduct(
            @Valid @ModelAttribute ProductDTO productDto,
            BindingResult result) {
        return "redirect:/index";
    }

//    @GetMapping("/edit")
//    public String showEditPage(
//            Model model,
//            @RequestParam int id
//    ) {
//        return "products/EditProduct";
      @GetMapping("/delete")
      public String deleteProduct(@RequestParam int id) {

       try
       {
        Product product = repo.findById(id).get();
       }
       catch (Exception ex)
       {
        System.out.println("Exception: " + ex.getMessage());
       }

        return "redirect:/products";
}

    }


