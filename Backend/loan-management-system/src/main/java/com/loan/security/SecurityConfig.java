package com.loan.security;

import java.util.List;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.CorsConfigurationSource;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;
@Configuration
public class SecurityConfig {

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
            .csrf(csrf -> csrf.disable())
            .cors(Customizer.withDefaults())
            .authorizeHttpRequests(auth -> auth
                .requestMatchers(
                    "/auth/**",
                    "/account/**",
                    "/api/users/**",
                    "/api/transactions/deposit",
                    "/api/transactions/withdraw",
                    "/api/transactions/transfer",
                    "/api/transactions/all",
                    "/api/loans/pending",
                    "/loan/apply",
                    "/loan/all",
                    "/loan/{id}",
                    "/loan/approve/**",
                    "/loan/reject/**",
                    "/loan/upload/**",
                    "/loan/download/**",
                    "/loan/schedule/**",
                    "/loan/calculate-interest/**",
                    "/loan/generate/**",
                    "/loan/repayment-schedule/**",
                    "/loan/**",
                    "/branches",                           // Public access to branches
                    "/branches/**",                        // Public access to all branch-related operations
                    "/employees",                          // Public access to employees
                    "/employees/**" 
                ).permitAll()
                .anyRequest().authenticated()
            )
            .httpBasic();
        return http.build();
    }

    @Bean
    public CorsConfigurationSource corsConfigurationSource() {
        CorsConfiguration config = new CorsConfiguration();
        config.setAllowedOrigins(List.of("http://localhost:3000"));
        config.setAllowedMethods(List.of("GET", "POST", "PUT", "DELETE", "OPTIONS"));
        config.setAllowedHeaders(List.of("*"));
        config.setAllowCredentials(true);

        UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
        source.registerCorsConfiguration("/**", config);
        return source;
    }
}