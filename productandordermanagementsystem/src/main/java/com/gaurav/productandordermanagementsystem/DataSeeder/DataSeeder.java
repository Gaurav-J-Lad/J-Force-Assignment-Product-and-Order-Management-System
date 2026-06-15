package com.gaurav.productandordermanagementsystem.DataSeeder;

import com.gaurav.productandordermanagementsystem.model.Users;
import com.gaurav.productandordermanagementsystem.repository.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DataSeeder implements CommandLineRunner {


    @Autowired
    private UserRepo userRepo;




    @Override
    public void run(String... args) throws Exception {

        if (!userRepo.existsById(1L)) {
            Users user = new Users();
            user.setUsername("admin");
            user.setPassword("admin123");
            user.setRole("ADMIN");
            userRepo.save(user);
            System.out.println("Admin Created");
        }



    }
}
