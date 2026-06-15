package com.gaurav.productandordermanagementsystem.controller;

import com.gaurav.productandordermanagementsystem.model.Products;
import com.gaurav.productandordermanagementsystem.model.Users;
import com.gaurav.productandordermanagementsystem.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin("*")
@RequestMapping("/users")
public class UserController {

    @Autowired
    private UserService userService;

    //  ====================== CREATE USER =============================
    @PostMapping("create")
    public ResponseEntity<Users> createUser(@RequestBody Users users){
        return ResponseEntity.ok(userService.createUser(users));
    }

    //  ====================== LOGIN USER =============================
    @PostMapping("login")
    public ResponseEntity<Users> loginUser(@RequestBody Users users){
        return ResponseEntity.ok(userService.loginUser(users.getUsername(), users.getPassword()));

    }

    // ======================= GET PRODUCTS LIST ========================
    @GetMapping
    public ResponseEntity<List<Products>> getProductsList(){
        return ResponseEntity.ok(userService.getProductsList());
    }





}
