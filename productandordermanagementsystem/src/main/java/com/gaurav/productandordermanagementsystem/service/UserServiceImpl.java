package com.gaurav.productandordermanagementsystem.service;

import com.gaurav.productandordermanagementsystem.model.Products;
import com.gaurav.productandordermanagementsystem.model.Users;
import com.gaurav.productandordermanagementsystem.repository.ProductsRepo;
import com.gaurav.productandordermanagementsystem.repository.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class UserServiceImpl implements UserService{

    @Autowired
    private UserRepo userRepo;

    @Autowired
    private ProductsRepo productsRepo;

    //  ====================== CREATE USER =============================
    @Override
    public Users createUser(Users users) {
        users.setRole("USER");

        return userRepo.save(users);
    }

    //  ====================== LOGIN USER =============================
    @Override
    public Users loginUser(String username, String password) {
        Optional<Users> optionalUsers = userRepo.findByUsername(username);
        if (optionalUsers.isPresent()) {
            Users users = optionalUsers.get();

            if (users.getPassword().equals(password)){
                return users;
            }
        }
        return null;
    }

    // ==================== GET PRODUCTS LIST ==========================
    @Override
    public List<Products> getProductsList() {
        return productsRepo.findAll();
    }



}
