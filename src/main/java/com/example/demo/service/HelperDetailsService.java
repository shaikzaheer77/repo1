package com.example.demo.service;

import com.example.demo.model.Helper;
import com.example.demo.repository.HelperRepository;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import java.util.Collections;

//@Service
//public class HelperDetailsService implements UserDetailsService {
//    private final HelperRepository helperRepository;
//    public HelperDetailsService(HelperRepository helperRepository) { this.helperRepository = helperRepository; }
//
//    @Override
//    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
//        Helper helper = helperRepository.findByUsername(username)
//                .orElseThrow(() -> new UsernameNotFoundException("User not found"));
//        return org.springframework.security.core.userdetails.User.builder()
//                .username(helper.getUsername())
//                .password(helper.getPassword())
//                .authorities(Collections.emptyList())
//                .build();
//    }
//}

@Service
public class HelperDetailsService implements UserDetailsService {
    private final HelperRepository helperRepository;

    // Constructor for dependency injection
    public HelperDetailsService(HelperRepository helperRepository) {
        this.helperRepository = helperRepository;
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        Helper helper = helperRepository.findByUsername(username)
                .orElseThrow(() -> new UsernameNotFoundException("User not found"));

        return org.springframework.security.core.userdetails.User.builder()
                .username(helper.getUsername())
                .password(helper.getPassword())
                .authorities("ROLE_HELPER") // Must start with ROLE_
                .build();
    }
}
