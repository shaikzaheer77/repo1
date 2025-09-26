 package com.example.demo.controller;


import java.util.ArrayList;
import java.util.List;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

//import com.example.demo.model.Products;
//import com.example.publicoauth.model.Users;

@RestController
// @CrossOrigin("localhost")
public class HelloController {

    @GetMapping("/api/hello")
    public String hello(@AuthenticationPrincipal Jwt jwt) {
    	System.out.println("controller is called");
        return "Hello, " + jwt.getClaimAsString("preferred_username");
    }
    
//    @PreAuthorize("hasRole('ROLE_ADMIN')")
//    @GetMapping("/api/users")
//    public List<Users> users(@AuthenticationPrincipal Jwt jwt) {
//    	System.out.println("users controller is called");
//    	
//        List<Users> usersList = new ArrayList<>();
//
//        usersList.add(new Users(1, "alice", "alice@example.com"));
//        usersList.add(new Users(2, "bob", "bob@example.com"));
//        usersList.add(new Users(3, "john", "john@example.com"));
//        usersList.add(new Users(4, "nova", "nova@example.com"));
//
//        return usersList;
//    }
//
//    @GetMapping("/api/products")
//    public List<Products> products(@AuthenticationPrincipal Jwt jwt) {
//        System.out.println("products controller is called");
//
//        List<Products> productList = new ArrayList<>();
//
//        productList.add(new Products(1, "Laptop", 1200.0));
//        productList.add(new Products(2, "Phone", 800.0));
//        productList.add(new Products(3, "samsung", 900.0));
//        productList.add(new Products(4, "vivo", 750.0));
//
//        return productList;
//    }

    
    @GetMapping("/public/welcome")
    public String welcome() {
        return "Welcome to the public endpoint !";
    }
}
