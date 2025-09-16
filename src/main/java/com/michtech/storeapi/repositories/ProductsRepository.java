/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */

package com.michtech.storeapi.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.michtech.storeapi.models.Products;

/**
 *
 * @author michs
 */
public interface ProductsRepository extends JpaRepository<Products, Integer> {

}
