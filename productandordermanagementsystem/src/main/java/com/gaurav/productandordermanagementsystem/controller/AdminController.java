package com.gaurav.productandordermanagementsystem.controller;

import com.gaurav.productandordermanagementsystem.dto.UpdatePriceQuantityAndStatusDTO;
import com.gaurav.productandordermanagementsystem.model.Products;
import com.gaurav.productandordermanagementsystem.service.AdminService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/admin")
@CrossOrigin("*")
public class AdminController {

    @Autowired
    private AdminService adminService;

    // ============================ ADD PRODUCTS ================================
    @PostMapping
    public ResponseEntity<Products> addProducts(@RequestBody Products products) {
        return ResponseEntity.ok(adminService.addProduct(products));
    }

    // ====================== UPDATE PRICE,QUANTITY,STATUS ===============================
    @PatchMapping("/{id}")
    public ResponseEntity<Products> updatePriceQuantityAndStatus(@PathVariable Long id, @RequestBody UpdatePriceQuantityAndStatusDTO updatePriceQuantityAndStatusDTO) {
        return ResponseEntity.ok(adminService.updatePriceQuantityAndStatus(id, updatePriceQuantityAndStatusDTO));
    }
}
