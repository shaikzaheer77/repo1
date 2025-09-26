//package com.example.demo.controller;
//
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.http.ResponseEntity;
//import org.springframework.security.authentication.AuthenticationManager;
//import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
//import org.springframework.security.core.AuthenticationException;
//import org.springframework.web.bind.annotation.PostMapping;
//import org.springframework.web.bind.annotation.RequestBody;
//import org.springframework.web.bind.annotation.RequestMapping;
//import org.springframework.web.bind.annotation.RestController;
//
//import com.example.demo.DTO.AuthRequest;
//import com.example.demo.DTO.AuthResponse;
//import com.example.demo.model.Helper;
//import com.example.demo.security.JwtUtil;
//import com.example.demo.service.AuthService;
////
////@RestController
////@RequestMapping("/api/auth")
////public class AuthController {
////	
////	@Autowired
////	private AuthService AuthService; 
////
////    private final AuthenticationManager authenticationManager;
////    private final JwtUtil jwtUtil;
////
////    public AuthController(AuthenticationManager authenticationManager, JwtUtil jwtUtil) {
////        this.authenticationManager = authenticationManager;
////        this.jwtUtil = jwtUtil;
////    }
////
////    // ✅ Signup Helper
////    @PostMapping("/signup")
////    public ResponseEntity<?> signupHelper(@RequestBody Helper helper) {
////        try {
////            Helper savedHelper = AuthService.signup(helper);
////            return ResponseEntity.ok(savedHelper);
////        } catch (RuntimeException e) {
////            return ResponseEntity.badRequest().body(e.getMessage());
////        }
////    }
////    
////    @PostMapping("/login")
////    public AuthResponse login(@RequestBody AuthRequest request) throws Exception {
////        try {
////            authenticationManager.authenticate(
////                new UsernamePasswordAuthenticationToken(request.getUsername(), request.getPassword())
////            );
////        } catch (AuthenticationException e) {
////            throw new Exception("Invalid username or password");
////        }
////        String token = jwtUtil.generateToken(request.getUsername());
////        return new AuthResponse(token);
////    }
//
//@RestController
//@RequestMapping("/api/auth")
//public class AuthController {
//
//    private final AuthService authService;
//    private final AuthenticationManager authenticationManager;
//    private final JwtUtil jwtUtil;
//
//    public AuthController(AuthService authService, AuthenticationManager authenticationManager, JwtUtil jwtUtil) {
//        this.authService = authService;
//        this.authenticationManager = authenticationManager;
//        this.jwtUtil = jwtUtil;
//    }
//
//    // ✅ Signup Helper
//    @PostMapping("/signup")
//    public ResponseEntity<?> signupHelper(@RequestBody Helper helper) {
//        try {
//            Helper savedHelper = authService.signup(helper);
//            return ResponseEntity.ok(savedHelper);
//        } catch (RuntimeException e) {
//            return ResponseEntity.badRequest().body(e.getMessage());
//        }
//    }
//
//    // ✅ Login Helper
//    @PostMapping("/login")
//    public ResponseEntity<AuthResponse> login(@RequestBody AuthRequest request) {
//        authenticationManager.authenticate(
//            new UsernamePasswordAuthenticationToken(request.getUsername(), request.getPassword())
//        );
//        String token = jwtUtil.generateToken(request.getUsername());
//        return ResponseEntity.ok(new AuthResponse(token));
//    }
//}
//


package com.example.demo.controller;

import java.util.HashMap;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.DTO.AuthRequest;
import com.example.demo.model.Helper;
import com.example.demo.repository.HelperRepository;
import com.example.demo.security.JwtUtil;
import com.example.demo.service.AuthService;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final AuthService authService;
    
    @Autowired
    private HelperRepository helperRepository;
    @Autowired
    private PasswordEncoder passwordEncoder;
    @Autowired
    private JwtUtil jwtUtil;


    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    // ✅ Signup
    @PostMapping("/signup")
    public ResponseEntity<?> signup(@RequestBody Helper helper) {
        try {
            Helper savedHelper = authService.signup(helper);
            return ResponseEntity.ok(savedHelper);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    // ✅ Login
//    @PostMapping("/login")
//    public ResponseEntity<?> login(@RequestBody AuthRequest request) {
//        try {
//            String token = authService.login(request.getUsername(), request.getPassword());
//            
//            // 2️⃣ Generate JWT token here
//            String token = jwtUtil.generateToken(helper.getUsername());
//            System.out.println("JWT Token: " + token); // ✅ for testing in console
//
//            return ResponseEntity.ok(new AuthResponse(token));
//        } catch (RuntimeException e) {
//            return ResponseEntity.status(401).body(e.getMessage());
//        }
//    }
    
    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody AuthRequest request) {
        try {
            Helper helper = helperRepository.findByUsername(request.getUsername())
                    .orElseThrow(() -> new RuntimeException("User not found"));

            if (!passwordEncoder.matches(request.getPassword(), helper.getPassword())) {
                throw new RuntimeException("Invalid credentials");
            }

            // ✅ Generate JWT token
            String token = jwtUtil.generateToken(helper.getUsername());
            System.out.println("JWT Token: " + token);

            // ✅ Return both token + helper details
            Map<String, Object> response = new HashMap<>();
            response.put("token", token);
            response.put("id", helper.getId());
            response.put("name", helper.getName());
            response.put("email", helper.getEmail());
            response.put("workType", helper.getWorkType());

            return ResponseEntity.ok(response);

        } catch (RuntimeException e) {
            return ResponseEntity.status(401).body(e.getMessage());
        }
    }


}

