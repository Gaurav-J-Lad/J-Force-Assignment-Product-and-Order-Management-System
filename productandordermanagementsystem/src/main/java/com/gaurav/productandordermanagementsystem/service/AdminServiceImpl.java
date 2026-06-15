package com.gaurav.productandordermanagementsystem.service;

import com.gaurav.productandordermanagementsystem.dto.UpdatePriceQuantityAndStatusDTO;
import com.gaurav.productandordermanagementsystem.model.Products;
import com.gaurav.productandordermanagementsystem.repository.ProductsRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class AdminServiceImpl implements AdminService {

    @Autowired
    private ProductsRepo productsRepo;

    // ============================ ADD PRODUCTS ================================
    @Override
    public Products addProduct(Products products) {
        products.setStatus("ENABLED");
        return productsRepo.save(products);
    }

    // ====================== UPDATE PRICE ===============================
    @Override
    public Products updatePriceQuantityAndStatus(Long id, UpdatePriceQuantityAndStatusDTO updatePriceQuantityAndStatusDTO) {
       Products products = productsRepo.findById(id).orElseThrow(() -> new RuntimeException("Price Not Updated"));
       if (updatePriceQuantityAndStatusDTO.getPrice()!=null){
           products.setPrice(updatePriceQuantityAndStatusDTO.getPrice());
       }

        if (updatePriceQuantityAndStatusDTO.getQuantity()!=null){
            products.setQuantity(updatePriceQuantityAndStatusDTO.getQuantity());
        }

        if (updatePriceQuantityAndStatusDTO.getStatus()!=null){
            products.setStatus(updatePriceQuantityAndStatusDTO.getStatus());
        }
       return productsRepo.save(products);
    }





}
