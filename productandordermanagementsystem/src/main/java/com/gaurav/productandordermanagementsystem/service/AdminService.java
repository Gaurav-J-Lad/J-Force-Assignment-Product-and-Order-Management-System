package com.gaurav.productandordermanagementsystem.service;

import com.gaurav.productandordermanagementsystem.dto.UpdatePriceQuantityAndStatusDTO;
import com.gaurav.productandordermanagementsystem.model.Products;

public interface AdminService {
    // ============================ ADD PRODUCTS ================================
    Products addProduct(Products products);

    // ====================== UPDATE PRICE,QUANTITY,STATUS ===============================
    Products updatePriceQuantityAndStatus(Long id, UpdatePriceQuantityAndStatusDTO updatePriceQuantityAndStatusDTO);

}
