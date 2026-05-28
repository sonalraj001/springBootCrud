package com.example.store.controller;

import com.example.store.entity.product;
import com.example.store.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/products")
@RequiredArgsConstructor
public class ProductController {

    private final ProductService productService;

    @PostMapping
    public product createProduct(@Validated @RequestBody product product){
        return productService.createProduct(product);
    }
    @PutMapping("/{id}")
    public product updateProduct(@PathVariable Long id, @Validated @RequestBody product product){
        return productService.updateProduct(id,product);
    }

    @GetMapping
    public List<product> getProduct(){
        return productService.getProduct();
    }

    @GetMapping("/{id}")
    public product getProductById(@PathVariable Long id){
        return productService.getProductById(id);
    }
    @DeleteMapping("/{id}")
    public void deleteProduct(@PathVariable Long id){
        productService.deleteProduct(id);
    }
}
