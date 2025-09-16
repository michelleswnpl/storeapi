/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package com.michtech.storeapi.controllers;

import java.util.Date;
import java.util.HashMap;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.michtech.storeapi.models.ProductDto;
import com.michtech.storeapi.models.Products;
import com.michtech.storeapi.repositories.ProductsRepository;

import jakarta.validation.Valid;

/**
 *
 * @author michs
 */
@RestController
@RequestMapping("api/products")
public class ProductsController {

    @Autowired
    private ProductsRepository repo;

    
    @GetMapping
    public List<Products> getProducts() {
        return repo.findAll();

    }


    @GetMapping("{id}")
    public ResponseEntity<Products> getProduct(@PathVariable int id) {
        Products product = repo.findById(id).orElse(null);
        
        if(product == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(product);
    }

    @PostMapping
    public ResponseEntity<Object> createProduct(@Valid @RequestBody ProductDto productDto, BindingResult result) {
        if(result.hasErrors())
        {
            var errorList = result.getAllErrors();
            var errorMap = new HashMap<String, String>();

            for(int i = 0; i < errorList.size(); i++) {
                var error = (FieldError) errorList.get(i);
                errorMap.put(error.getField(), error.getDefaultMessage());
            }

            return ResponseEntity.badRequest().body(errorMap);
        }

        Products product = new Products();
        product.setName(productDto.getName());
        product.setBrand(productDto.getBrand());
        product.setCategory(productDto.getCategory());
        product.setDescription(productDto.getDescription());
        product.setPrice(productDto.getPrice());
        product.setCreatedAt(new Date());


        repo.save(product);


        return ResponseEntity.ok(product);
    }

    @PutMapping("{id}")
    public ResponseEntity<Object> updateProduct(@PathVariable int id,
        @Valid @RequestBody ProductDto productDto,
        BindingResult result) {
       
            Products product = repo.findById(id).orElse(null);
            if(product == null) {
                return ResponseEntity.notFound().build();
            }

            double price = 0;

            try {
                //price = Double.parseDouble(productDto.getPrice());
                price = productDto.getPrice();
            }
            catch(Exception ex) {
                result.addError(new FieldError("productDto", "price", "Price should be a number"));
            }

           if(result.hasErrors())
            {
            var errorList = result.getAllErrors();
            var errorMap = new HashMap<String, String>();

            for(int i = 0; i < errorList.size(); i++) {
                var error = (FieldError) errorList.get(i);
                errorMap.put(error.getField(), error.getDefaultMessage());
            }
            return ResponseEntity.badRequest().body(errorMap);
        }

        product.setName(productDto.getName());
        product.setBrand(productDto.getBrand());
        product.setCategory(productDto.getCategory());
        product.setDescription(productDto.getDescription());
        product.setPrice(price);

        repo.save(product);

        return ResponseEntity.ok(product);
        
    }


    @DeleteMapping("(id)")
    public ResponseEntity <Object> deleteProduct(@PathVariable int id)
    {
        Products product = repo.findById(id).orElse(null);
        if(product == null) {
            return ResponseEntity.notFound().build();
        }

        repo.delete(product);
        return ResponseEntity.ok().build();
    }

}
