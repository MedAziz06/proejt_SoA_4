package org.example.projet_livre.security;

import java.util.Collections;
import java.util.Arrays;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.CorsConfigurationSource;

@Configuration
@EnableWebSecurity
public class SecurityConfig {
    
    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http.sessionManagement(session -> 
                session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
            .csrf(csrf -> csrf.disable())
            .cors(cors -> cors.configurationSource(new CorsConfigurationSource() {
                @Override
                public CorsConfiguration getCorsConfiguration(HttpServletRequest request) {
                    CorsConfiguration corsConfig = new CorsConfiguration();
                    corsConfig.setAllowedOrigins(Collections.singletonList("http://localhost:4200"));
                    corsConfig.setAllowedMethods(Arrays.asList("GET", "POST", "PUT", "DELETE", "OPTIONS"));
                    corsConfig.setAllowedHeaders(Arrays.asList("Authorization", "Content-Type", "Accept", "Origin"));
                    corsConfig.setExposedHeaders(Collections.singletonList("Authorization"));
                    return corsConfig;
                }
            }))
            .authorizeHttpRequests(requests -> requests
                // Autoriser les préflight CORS
                .requestMatchers(HttpMethod.OPTIONS, "/**").permitAll()
                
                // Endpoints livres accessibles sans authentification (dev)
                .requestMatchers(HttpMethod.GET, "/livres/all").permitAll()
                .requestMatchers(HttpMethod.GET, "/livres/getbyid/**").permitAll()
                .requestMatchers(HttpMethod.GET, "/livres/livresaut/**").permitAll()
                
                // Endpoints livres modificateurs réservés ADMIN
                .requestMatchers(HttpMethod.POST, "/livres/addlivre").hasAuthority("ADMIN")
                .requestMatchers(HttpMethod.PUT, "/livres/updatelivre").hasAuthority("ADMIN")
                .requestMatchers(HttpMethod.DELETE, "/livres/dellivre/**").hasAuthority("ADMIN")
                
                // Endpoints auteurs accessibles sans authentification (dev)
                .requestMatchers(HttpMethod.GET, "/auteurs/**").permitAll()
                
                // Toutes les autres requêtes nécessitent une authentification
                .anyRequest().authenticated())
            .addFilterBefore(new JWTAuthorizationFilter(),
                           UsernamePasswordAuthenticationFilter.class);
        
        return http.build();
    }
}