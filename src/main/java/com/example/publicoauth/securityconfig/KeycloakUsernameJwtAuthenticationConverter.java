package com.example.publicoauth.securityconfig;

import java.util.Collection;

import org.springframework.core.convert.converter.Converter;
import org.springframework.security.authentication.AbstractAuthenticationToken;   // ✅ correct import
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.security.oauth2.server.resource.authentication.JwtAuthenticationToken;

import com.example.demo.service.DemoUserDetailsService;

public class KeycloakUsernameJwtAuthenticationConverter implements Converter<Jwt, AbstractAuthenticationToken> {

    private final DemoUserDetailsService demoUserDetailsService;

    public KeycloakUsernameJwtAuthenticationConverter(DemoUserDetailsService demoUserDetailsService) {
        this.demoUserDetailsService = demoUserDetailsService;
    }

    @Override
    public AbstractAuthenticationToken convert(Jwt jwt) {
        // Extract username from Keycloak token
        String username = jwt.getClaimAsString("preferred_username");
        if (username == null) {
            username = jwt.getSubject(); // fallback
        }

        // Load user from your DB
        UserDetails user = demoUserDetailsService.loadUserByUsername(username);

        // Get authorities from DB
        Collection<? extends GrantedAuthority> authorities = user.getAuthorities();

        // Return Spring Security authentication token
        return new JwtAuthenticationToken(jwt, authorities, username);
    }
}
