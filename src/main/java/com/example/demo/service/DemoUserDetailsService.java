// DemoUserDetailsService.java
package com.example.demo.service;

import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.stereotype.Service;
import org.springframework.jdbc.core.JdbcTemplate;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class DemoUserDetailsService implements UserDetailsService {
    private final JdbcTemplate jdbc;

    public DemoUserDetailsService(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        // Check user exists
        Integer count = jdbc.queryForObject(
            "select count(1) from app_user where username = ?",
            Integer.class, username);

        if (count == null || count == 0) {
            throw new UsernameNotFoundException("User not found: " + username);
        }

        // Fetch authorities
        List<String> auths = jdbc.queryForList(
            "select authority from app_authority where username = ?",
            String.class, username);

        List<SimpleGrantedAuthority> authorities = auths.stream()
            .map(SimpleGrantedAuthority::new)
            .collect(Collectors.toList());

        // Password not used for JWT-based auth, so blank
        return new User(username, "", authorities);
    }

    // Optional helper to auto-provision a user if they don't exist
    public UserDetails createIfNotExists(String username) {
        Integer count = jdbc.queryForObject("select count(1) from app_user where username = ?", Integer.class, username);
        if (count == null || count == 0) {
            jdbc.update("insert into app_user(username, enabled) values (?, true)", username);
            jdbc.update("insert into app_authority(username, authority) values (?, ?)", username, "ROLE_USER");
        }
        return loadUserByUsername(username);
    }
}
