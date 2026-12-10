package ca.sheridancollege.stripegroup.controllers;

import java.util.List;
import java.util.Optional;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.CrossOrigin;

import ca.sheridancollege.stripegroup.beans.Product;

import ca.sheridancollege.stripegroup.services.ProductService;
import lombok.AllArgsConstructor;

@RestController
@RequestMapping("/api/v1/products")
@CrossOrigin(origins = "http://localhost:4200")
@AllArgsConstructor
public class ProductController {

    private ProductService productService;

  
    @GetMapping
    public List<Product> findAll() {
        return productService.findAll();
    }


    @GetMapping("/{id}")
    public Optional<Product> findById(@PathVariable Long id) {
        return productService.findById(id);
    }
}