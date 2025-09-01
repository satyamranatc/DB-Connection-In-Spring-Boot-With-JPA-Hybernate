package com.example.demo.Controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.Models.ProductModel;
import com.example.demo.Repository.ProductRepo;

@RestController
@CrossOrigin("*")
@RequestMapping("/api/products")
public class ProductController 
{

    @Autowired
    private ProductRepo productRepo;

    @GetMapping("/")
    public String getData()
    {
        return "Hello";
    }
    @GetMapping("/list")
    public List<ProductModel> getProducts()
    {
        return productRepo.findAll();
    }

    @PostMapping("/save")
    public String postProducts(@RequestBody ProductModel product)
    {   
        productRepo.save(product);
        return "Product Saved";
    }


    
}
