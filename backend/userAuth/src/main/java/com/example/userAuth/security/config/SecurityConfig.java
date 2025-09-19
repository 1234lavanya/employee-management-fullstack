package com.example.userAuth.security.config;

import java.util.Arrays;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.CorsConfigurationSource;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;

import com.example.userAuth.security.filter.JwtFilter;

@Configuration
@EnableWebSecurity
@EnableMethodSecurity(prePostEnabled = true)
public class SecurityConfig {
	 @Autowired private JwtFilter jwtFilter;
	 @Bean
	    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
		   http
           .csrf().disable()
           .cors()
           .and()
           .authorizeHttpRequests()
               // 
               .requestMatchers(
                   "/v3/api-docs/**",
                   "/swagger-ui/**",
                   "/swagger-ui.html",
                   "/swagger-resources/**",
                   "/webjars/**"
               ).permitAll()
             
               .requestMatchers(
                   "/UserRegistration/Creation/RegisterUser",
                   "/UserRegistration/Creation/login"
               ).permitAll()
               .requestMatchers(HttpMethod.POST, "/Employee/Details/createEmployee").hasRole("ADMIN")
               .requestMatchers(HttpMethod.PUT, "/Employee/Details/updateEmplyeeById").hasRole("ADMIN")
               .requestMatchers(HttpMethod.DELETE, "/Employee/Details/deleteEmployee").hasRole("ADMIN")
               .requestMatchers(HttpMethod.GET, "/Employee/Details/getAllEmployees").hasAnyRole("USER", "ADMIN")
               .requestMatchers(HttpMethod.GET, "/Employee/Details/getEmployeeById").hasAnyRole("USER", "ADMIN")
               .anyRequest().authenticated()
           .and()
           .sessionManagement()
               .sessionCreationPolicy(SessionCreationPolicy.STATELESS);

       http.addFilterBefore(jwtFilter, UsernamePasswordAuthenticationFilter.class);

       return http.build();
   }

   @Bean
   public CorsConfigurationSource corsConfigurationSource() {
       CorsConfiguration configuration = new CorsConfiguration();
       configuration.setAllowedOrigins(Arrays.asList("http://localhost", "http://127.0.0.1:5500")); 
       configuration.setAllowedMethods(Arrays.asList("GET", "POST", "PUT", "DELETE", "OPTIONS"));
       configuration.setAllowedHeaders(Arrays.asList("*"));
       configuration.setAllowCredentials(true);

       UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
       source.registerCorsConfiguration("/**", configuration);
       return source;
   }
}
