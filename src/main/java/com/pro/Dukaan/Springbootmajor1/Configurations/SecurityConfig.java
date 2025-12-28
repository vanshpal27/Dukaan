package com.pro.Dukaan.Springbootmajor1.Configurations;

import com.pro.Dukaan.Springbootmajor1.Security.JwtAuthenticationEntryPoint;
import com.pro.Dukaan.Springbootmajor1.Security.JwtAuthenticationFilter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
@EnableMethodSecurity(prePostEnabled = true)
public class SecurityConfig {

    @Autowired
    private JwtAuthenticationFilter jwtAuthenticationFilter;

    @Autowired
    private JwtAuthenticationEntryPoint jwtAuthenticationEntryPoint;

    final String[] PUBLIC_URLS =
    {

    };

     @Bean
    public  SecurityFilterChain securityFilterChain(HttpSecurity httpSecurity) throws Exception {
         httpSecurity.csrf(httpSecurityCsrfConfigurer -> httpSecurityCsrfConfigurer.disable());
         httpSecurity.cors(httpSecurityCorsConfigurer -> httpSecurityCorsConfigurer.disable());
         httpSecurity.authorizeHttpRequests(authorizationManagerRequestMatcherRegistry -> {
             authorizationManagerRequestMatcherRegistry.requestMatchers(HttpMethod.DELETE,"/user/**").hasRole("ADMIN")
                     .requestMatchers(HttpMethod.GET,"/user/**").permitAll()
                     .requestMatchers(HttpMethod.POST,"/auth/generate-token","/auth/generate-googleIdToken","/auth/generate-fromRefreshToken").permitAll()
                     .requestMatchers("/swagger-ui/**", "/webjars/**", "swagger-resources/**","/v3/api-docs").permitAll()
                     .requestMatchers("/auth/**").authenticated()
                     .anyRequest().permitAll();

         });
//           httpSecurity.httpBasic(Customizer.withDefaults());

         httpSecurity.exceptionHandling(ex -> ex.authenticationEntryPoint(jwtAuthenticationEntryPoint));
         httpSecurity.sessionManagement(ss -> ss.sessionCreationPolicy(SessionCreationPolicy.STATELESS));
         httpSecurity.addFilterBefore(jwtAuthenticationFilter, UsernamePasswordAuthenticationFilter.class);
         return httpSecurity.build();

     }
}
