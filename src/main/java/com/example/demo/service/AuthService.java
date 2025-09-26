//package com.example.demo.service;
//
//import java.util.Optional;
//
//import org.springframework.security.crypto.password.PasswordEncoder;
//import org.springframework.stereotype.Service;
//
//import com.example.demo.model.Helper;
//import com.example.demo.model.HelperStatus;
//import com.example.demo.repository.HelperRepository;
//import com.example.demo.security.JwtUtil;
//
//@Service
//public class AuthService {
//
//    private final HelperRepository helperRepository;
//    private final PasswordEncoder passwordEncoder;
//    private final JwtUtil jwtUtil;
//
//    public AuthService(HelperRepository helperRepository, PasswordEncoder passwordEncoder, JwtUtil jwtUtil) {
//        this.helperRepository = helperRepository;
//        this.passwordEncoder = passwordEncoder;
//        this.jwtUtil = jwtUtil;
//    }
//
//    // Signup
//    public Helper signup(Helper helper) {
//        if (helperRepository.findByEmail(helper.getEmail()).isPresent()) {
//            throw new RuntimeException("Email already exists");
//        }
//        helper.setPassword(passwordEncoder.encode(helper.getPassword()));
//        helper.setStatus(HelperStatus.AVAILABLE);
//        return helperRepository.save(helper);
//    }
//
//    
//
//    // Login -> return JWT
// // Login -> return JWT
//    public String login(String username, String password) {
//        Optional<Helper> helperOpt = helperRepository.findByUsername(username);
//        if (helperOpt.isPresent()) {
//            Helper helper = helperOpt.get();
//            if (passwordEncoder.matches(password, helper.getPassword())) {
//                return jwtUtil.generateToken(helper.getUsername()); // generate token with username
//            }
//        }
//        throw new RuntimeException("Invalid credentials");
//    }
//
//
//}

package com.example.demo.service;

import com.example.demo.model.Helper;
import com.example.demo.repository.HelperRepository;
import com.example.demo.security.JwtUtil;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class AuthService {

    private final HelperRepository helperRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil;

    public AuthService(HelperRepository helperRepository, PasswordEncoder passwordEncoder, JwtUtil jwtUtil) {
        this.helperRepository = helperRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtUtil = jwtUtil;
    }

    // ✅ Signup
    public Helper signup(Helper helper) {
        if (helperRepository.findByUsername(helper.getUsername()).isPresent()) {
            throw new RuntimeException("Username already exists");
        }
        helper.setPassword(passwordEncoder.encode(helper.getPassword()));
        return helperRepository.save(helper);
    }

    // ✅ Login
    public String login(String username, String rawPassword) {
        Optional<Helper> helperOpt = helperRepository.findByUsername(username);
        if (helperOpt.isPresent()) {
            Helper helper = helperOpt.get();
            if (passwordEncoder.matches(rawPassword, helper.getPassword())) {
                return jwtUtil.generateToken(helper.getUsername());
            }
        }
        throw new RuntimeException("Invalid username or password");
    }
}

