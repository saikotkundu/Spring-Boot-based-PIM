package com.example.demo.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.NoOpPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }


    @Bean
    public AuthenticationManager authenticationManager(AuthenticationConfiguration config) throws Exception {
        return config.getAuthenticationManager();
    }

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
                .csrf(AbstractHttpConfigurer::disable)
                .authorizeHttpRequests(
                        authorizeRequests -> authorizeRequests
                                .requestMatchers(HttpMethod.GET, "/api/products/view/discount").hasRole("USER")
                                .requestMatchers(HttpMethod.PUT, "/api/cart/change_quantity/{id}").hasRole("USER")
                                .requestMatchers(HttpMethod.DELETE, "/api/cart/delete/{id}").hasRole("USER")
                                .requestMatchers(HttpMethod.POST, "/api/user/add").permitAll()
                                .requestMatchers(HttpMethod.POST, "/api/wishlist/add").hasRole("USER")

                                .requestMatchers(HttpMethod.GET,"/api/wishlist/view/{user_id}").hasRole("USER")
                                .requestMatchers(HttpMethod.GET, "/api/cart/view/{user_id} ").hasRole("USER")

                                .requestMatchers(HttpMethod.POST, "/api/cart/add/**").hasRole("USER")

                                .requestMatchers(HttpMethod.GET, "/api/generate_invoice/**").hasRole("ADMIN")

                                .requestMatchers(HttpMethod.GET, "/api/**").hasRole("ADMIN")
                                .requestMatchers(HttpMethod.POST, "/api/**").hasRole("ADMIN")
                                .requestMatchers(HttpMethod.PUT, "/api/**").hasRole("ADMIN")
                                .requestMatchers(HttpMethod.DELETE, "/api/**").hasRole("ADMIN")

//                                .requestMatchers(HttpMethod.GET, "/api/**").permitAll()
//                                .requestMatchers(HttpMethod.POST, "/api/**").permitAll()
//                                .requestMatchers(HttpMethod.PUT, "/api/**").permitAll()
//                                .requestMatchers(HttpMethod.DELETE, "/api/**").permitAll()

                )
                .httpBasic(Customizer.withDefaults());
        return http.build();
    }
}
