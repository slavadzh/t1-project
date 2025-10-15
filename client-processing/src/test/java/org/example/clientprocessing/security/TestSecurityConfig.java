package org.example.clientprocessing.security;

import org.springframework.boot.test.context.TestConfiguration;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Primary;
import org.mockito.Mockito;

@TestConfiguration
public class TestSecurityConfig {

    @Bean
    @Primary
    public JWTAuthFilter jwtAuthFilter() {
        return Mockito.mock(JWTAuthFilter.class);
    }

    @Bean
    @Primary
    public JwtUtil jwtUtil() {
        return Mockito.mock(JwtUtil.class);
    }

    @Bean
    @Primary
    public UserDetailsServiceImpl userDetailsService() {
        return Mockito.mock(UserDetailsServiceImpl.class);
    }
}