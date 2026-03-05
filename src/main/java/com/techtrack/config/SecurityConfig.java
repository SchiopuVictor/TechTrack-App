package com.techtrack.config;

import com.techtrack.entity.Functie;
import com.techtrack.filters.JwtAuthentificationFilter;
import lombok.AllArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatus;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.HttpStatusEntryPoint;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@EnableWebSecurity
@AllArgsConstructor
@Configuration
public class SecurityConfig {
    private final UserServices userServices;
    private final JwtAuthentificationFilter  jwtAuthentificationFilter;

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public AuthenticationProvider authenticationProvider() {
        DaoAuthenticationProvider provider = new DaoAuthenticationProvider();
        provider.setPasswordEncoder(passwordEncoder());
        provider.setUserDetailsService(userServices);
        return provider;
    }

    @Bean
    public AuthenticationManager authenticationManager(AuthenticationConfiguration config) throws Exception {
        return config.getAuthenticationManager();
    }

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
                .sessionManagement(c-> c
                        .sessionCreationPolicy(SessionCreationPolicy.STATELESS))
                .csrf(AbstractHttpConfigurer::disable)
                .authorizeHttpRequests(c-> c
                        .requestMatchers(HttpMethod.POST,"/angajat/**")
                        .hasRole(Functie.PROFESOR.name())
                        .requestMatchers(HttpMethod.DELETE,"/angajat/**")
                        .hasRole(Functie.PROFESOR.name())
                        .requestMatchers(HttpMethod.POST,"/echipament/**")
                        .hasRole(Functie.PROFESOR.name())
                        .requestMatchers(HttpMethod.DELETE,"/echipament/**")
                        .hasRole(Functie.PROFESOR.name())
                        .requestMatchers(HttpMethod.POST,"/dep/**")
                        .hasRole(Functie.PROFESOR.name())
                        .requestMatchers(HttpMethod.DELETE,"/dep/**")
                        .hasRole(Functie.PROFESOR.name())
                        .requestMatchers(HttpMethod.POST,"/location/**")
                        .hasRole(Functie.PROFESOR.name())
                        .requestMatchers(HttpMethod.DELETE,"/location/**")
                        .hasRole(Functie.PROFESOR.name())
                        .requestMatchers(HttpMethod.POST,"/transfer/**")
                        .hasRole(Functie.PROFESOR.name())
                        .requestMatchers(HttpMethod.DELETE,"/transfer/**")
                        .hasRole(Functie.PROFESOR.name())
                        .requestMatchers(HttpMethod.POST,"/mentenanta/**")
                        .hasRole(Functie.PROFESOR.name())
                        .requestMatchers(HttpMethod.DELETE,"/mentenanta/**")
                        .hasRole(Functie.PROFESOR.name())
                        .requestMatchers(
                                "/v3/api-docs/**",
                                "/swagger-ui/**",
                                "/swagger-ui.html"
                        ).permitAll()
                        .requestMatchers("/auth/login").permitAll()
                        .requestMatchers("/auth/refresh").permitAll()
                        .requestMatchers("/admin/hello").hasRole(Functie.PROFESOR.name())
                        .anyRequest().authenticated()
                ).addFilterBefore(jwtAuthentificationFilter, UsernamePasswordAuthenticationFilter.class)
                .exceptionHandling(c->{
                    c.authenticationEntryPoint(new HttpStatusEntryPoint(HttpStatus.UNAUTHORIZED));
                    c.accessDeniedHandler((req,res,ex)->{
                        res.setStatus(HttpStatus.FORBIDDEN.value());
                    });
                });
        return http.build();
    }
}
