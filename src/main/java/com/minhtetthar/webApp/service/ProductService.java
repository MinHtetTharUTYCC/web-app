package com.minhtetthar.webApp.service;

import com.minhtetthar.webApp.model.Product;
import com.minhtetthar.webApp.repository.ProductRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@Service
public class ProductService {
    @Autowired
    ProductRepo productRepo;

    List<Product> products = new ArrayList<>(Arrays.asList(
            new Product(101,"IPhone",50000),
            new Product(102,"Canon Camera",20000)
    ));

    public List<Product> getProducts(){
        return productRepo.findAll();
    }

    public Product getProductById(int productId){
        return productRepo.findById(productId).orElse(new Product());
    }

    public  void addProduct(Product product){
        productRepo.save(product);
    }

    public void updateProduct(Product product) {
        productRepo.save(product);
    }

    public void deleteProduct(int productId) {
        productRepo.deleteById(productId);
    }
}
