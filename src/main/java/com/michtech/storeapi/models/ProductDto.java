/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package com.michtech.storeapi.models;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Size;

//Data Transfer Object

/**
 *
 * @author michs
 */

public class ProductDto {

    @NotEmpty(message="The name of the product is required")
    private String name;

    @NotEmpty(message="The name of the brand is required")
    private String brand;

    @NotEmpty(message="The name of the category is required")
    private String category;

    @Min(0)
    private double price;

    @Size(min=10, message="Description should be atleast 10 characters")
    @Size(max=2000, message="Description should not be more than 2000 characters")
    private String description;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    
}
