package com.ayman.NTP.config;

import com.ayman.NTP.model.entities.Roles;
import lombok.AllArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
@AllArgsConstructor
public class SecurityConfig
{
    @Bean
    public PasswordEncoder passwordEncoder()
    {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public SecurityFilterChain securityFilterChain (HttpSecurity http, JwtAuthFilter jwtAuthFilter) throws Exception
    {
        http.csrf(AbstractHttpConfigurer::disable)
                .sessionManagement(sm ->
                        sm.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
                .addFilterBefore(jwtAuthFilter, org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter.class)
                .authorizeHttpRequests(auth ->
                // Admin-only endpoints
                auth.requestMatchers(HttpMethod.GET, "/users").hasRole(Roles.ADMIN.toString())
                        .requestMatchers(HttpMethod.GET, "/users/{id}").hasRole(Roles.ADMIN.toString())
                        .requestMatchers(HttpMethod.DELETE, "/users/{id}").hasRole(Roles.ADMIN.toString())
                        .requestMatchers(HttpMethod.GET, "/reports").hasRole(Roles.ADMIN.toString())
                        .requestMatchers(HttpMethod.GET, "/reports/{reportId}").hasRole(Roles.ADMIN.toString())
                        .requestMatchers(HttpMethod.GET, "/reports/status/{status}").hasRole(Roles.ADMIN.toString())
                        .requestMatchers(HttpMethod.PATCH, "/reports/updateReportStatus/{reportId}").hasRole(Roles.ADMIN.toString())
                        // Any role endpoints (authenticated users)
                        .requestMatchers(HttpMethod.POST, "/users").permitAll()
                        .requestMatchers(HttpMethod.POST, "/auth/login").permitAll()
                        .requestMatchers("/swagger-ui/**").permitAll()
                        .requestMatchers("/swagger-ui.html").permitAll()
                        .requestMatchers("/v3/api-docs/**").permitAll()
                        .requestMatchers(HttpMethod.GET, "/reports/user/{userId}").authenticated()
                        .requestMatchers(HttpMethod.POST, "/reports/createReport").authenticated()
                        .requestMatchers(HttpMethod.DELETE, "/reports/{reportId}").authenticated());
        return http.build();
    }
}
