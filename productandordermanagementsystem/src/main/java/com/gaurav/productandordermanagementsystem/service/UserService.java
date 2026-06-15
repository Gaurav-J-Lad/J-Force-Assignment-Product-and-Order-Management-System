package com.gaurav.productandordermanagementsystem.service;

import com.gaurav.productandordermanagementsystem.model.Products;
import com.gaurav.productandordermanagementsystem.model.Users;

import java.util.List;

public interface UserService {

    //  ====================== CREATE USER =============================
    Users createUser(Users users);

    //  ====================== LOGIN USER =============================
    Users loginUser(String username, String password);

    //  ====================== LOGIN USER =============================
    List<Products> getProductsList();
}
