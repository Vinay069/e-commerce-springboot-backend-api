package com.vinay069.E_commerce.Service;

import com.vinay069.E_commerce.Model.Product;
import com.vinay069.E_commerce.Repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {

    @Autowired
    ProductRepository productRepo;

    public List<Product> getAllProducts(){
        return productRepo.findAll();
    }

    public Product addProduct(Product prod){
        return productRepo.save(prod);
    }

    public Product updateProduct(Product prod){
        return productRepo.save(prod);
    }

    public void deleteById(int prodId){
        productRepo.deleteById(prodId);
    }

    public Product getById(int prodId){
        return productRepo.findById(prodId)
                .orElseThrow(() ->
                        new RuntimeException("Product not found"));
    }

    public List<Product> searcchProducts(String keyword){
        return productRepo.searchProducts(keyword);
    }



}