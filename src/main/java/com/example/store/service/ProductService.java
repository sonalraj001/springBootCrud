package com.example.store.service;

import com.example.store.entity.product;
import com.example.store.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductService {

    private final ProductRepository productRepository;

    public product createProduct( product product){
        return  productRepository.save(product);
    }

    public product updateProduct( Long id, product product){
        product existingProduct =  productRepository.findById(id)
                .orElseThrow(()->new RuntimeException("Product not Found with id" + id));

        existingProduct.setName(product.getName());
        existingProduct.setCategory(product.getCategory());
        existingProduct.setDescription(product.getDescription());
        existingProduct.setStockQuantity(product.getStockQuantity());

        return productRepository.save(existingProduct);
    }


    public List<product> getProduct(){
        return productRepository.findAll();
    }


    public product getProductById( Long id){
        return productRepository.findById(id)
                .orElseThrow(()->new RuntimeException("product not found with id" + id));
    }

    public void deleteProduct( Long id){
        productRepository.deleteById(id);
    }
}
