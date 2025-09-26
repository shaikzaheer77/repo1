//package com.example.demo.security;
//
//import java.util.List;
//
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.context.annotation.Bean;
//import org.springframework.context.annotation.Configuration;
//import org.springframework.http.HttpMethod;
//import org.springframework.security.authentication.AuthenticationManager;
//import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
//import org.springframework.security.config.annotation.web.builders.HttpSecurity;
//import org.springframework.security.web.SecurityFilterChain;
//import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
//import org.springframework.security.web.util.matcher.AntPathRequestMatcher;
//import org.springframework.web.cors.CorsConfiguration;
//import org.springframework.web.cors.CorsConfigurationSource;
//import org.springframework.web.cors.UrlBasedCorsConfigurationSource;
//
//@Configuration
//public class SecurityConfig {
//
//    @Autowired
//    private JwtAuthenticationFilter jwtAuthenticationFilter;
//
//    @Bean
//    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
//        http
//            .csrf(csrf -> csrf.disable())
//            .cors(cors -> cors.configurationSource(corsConfigurationSource()))
//            .authorizeHttpRequests(auth -> auth
//                // Allow preflight requests
//                .requestMatchers(HttpMethod.OPTIONS, "/**").permitAll()
//                .requestMatchers(
//                        "/api/auth/**",
//                        "/user/**",         
//                        "/h2-console/**",
//                        "/worktypes/**"
//                    ).permitAll()                
//                .requestMatchers("/bookings/helper/**").hasAuthority("ROLE_HELPER")
////                .requestMatchers("/bookings/worktype/**").hasAuthority("ROLE_HELPER")  // ✅ ADD THIS
//                .requestMatchers("/bookings/worktype/**").authenticated()
//                .requestMatchers("/bookings/helpers/completed/**").authenticated()
//                .requestMatchers(new AntPathRequestMatcher("/bookings/*/accept", "POST"))
//                .hasAuthority("ROLE_HELPER")                .requestMatchers("/bookings/**", "/assignments/**", "/helpers/skilledhelpers").authenticated()
//                .anyRequest().authenticated()
//            )
//            .formLogin(form -> form.disable())
//            .httpBasic(basic -> basic.disable());
//
//        http.addFilterBefore(jwtAuthenticationFilter, UsernamePasswordAuthenticationFilter.class);
//
//        // Disable frame options for H2 console
//        http.headers(headers -> headers.frameOptions(frame -> frame.disable()));
//
//        return http.build();
//    }
//
//    @Bean
//    public AuthenticationManager authenticationManager(AuthenticationConfiguration authConfig) throws Exception {
//        return authConfig.getAuthenticationManager();
//    }
//
//    @Bean
//    public CorsConfigurationSource corsConfigurationSource() {
//        CorsConfiguration configuration = new CorsConfiguration();
//        configuration.setAllowedOrigins(List.of("http://localhost:3000", "http://192.168.1.11:3000"));
//        configuration.setAllowedMethods(List.of("GET","POST","PUT","DELETE","OPTIONS"));
//        configuration.setAllowedHeaders(List.of("*"));
//        configuration.setAllowCredentials(true);
//
//        UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
//        source.registerCorsConfiguration("/**", configuration);
//
//        return source;
//    }
//}



package com.example.demo.security;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.security.web.util.matcher.AntPathRequestMatcher;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.CorsConfigurationSource;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;

@Configuration
public class SecurityConfig {

    @Autowired
    private JwtAuthenticationFilter jwtAuthenticationFilter;

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
            .csrf(csrf -> csrf.disable())
            .cors(cors -> cors.configurationSource(corsConfigurationSource()))
            .authorizeHttpRequests(auth -> auth
                // ✅ Allow preflight requests
                .requestMatchers(HttpMethod.OPTIONS, "/**").permitAll()

                // ✅ Public endpoints (no authentication required)
                .requestMatchers(
                        "/api/auth/**",
                        "/user/**",         
                        "/h2-console/**",
                        "/worktypes/**"
                ).permitAll()

                // ✅ Helper-only endpoints
                .requestMatchers("/bookings/helper/**").hasAuthority("ROLE_HELPER")
                .requestMatchers("/bookings/worktype/**").authenticated()
                .requestMatchers("/bookings/helpers/completed/**").authenticated()

                // ✅ Booking actions (only helpers can call these)
                .requestMatchers(new AntPathRequestMatcher("/bookings/*/accept", "POST")).hasAuthority("ROLE_HELPER")
                .requestMatchers(new AntPathRequestMatcher("/bookings/*/reject/*", "POST")).hasAuthority("ROLE_HELPER")
                .requestMatchers(new AntPathRequestMatcher("/bookings/*/complete", "POST")).hasAuthority("ROLE_HELPER")
                .requestMatchers(new AntPathRequestMatcher("/bookings/*/checkin", "POST")).hasAuthority("ROLE_HELPER")
                .requestMatchers(new AntPathRequestMatcher("/bookings/*/checkout", "POST")).hasAuthority("ROLE_HELPER")
                // ✅ All other bookings/assignments require authentication
                
                .requestMatchers("/bookings/income/**").hasAnyRole("ADMIN", "HELPER")
                .requestMatchers("/bookings/**", "/assignments/**", "/helpers/skilledhelpers").authenticated()

                // ✅ Everything else needs authentication
                .anyRequest().authenticated()
            )
            .formLogin(form -> form.disable())
            .httpBasic(basic -> basic.disable());

        http.addFilterBefore(jwtAuthenticationFilter, UsernamePasswordAuthenticationFilter.class);

        // ✅ Disable frame options for H2 console
        http.headers(headers -> headers.frameOptions(frame -> frame.disable()));

        return http.build();
    }

    @Bean
    public AuthenticationManager authenticationManager(AuthenticationConfiguration authConfig) throws Exception {
        return authConfig.getAuthenticationManager();
    }

    @Bean
    public CorsConfigurationSource corsConfigurationSource() {
        CorsConfiguration configuration = new CorsConfiguration();
        configuration.setAllowedOrigins(List.of("http://localhost:3000", "http://192.168.1.11:3000"));
        configuration.setAllowedMethods(List.of("GET", "POST", "PUT", "DELETE", "OPTIONS"));
        configuration.setAllowedHeaders(List.of("*"));
        configuration.setAllowCredentials(true);

        UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
        source.registerCorsConfiguration("/**", configuration);

        return source;
    }
}

