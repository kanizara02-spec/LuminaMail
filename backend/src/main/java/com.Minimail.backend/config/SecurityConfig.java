package com.Minimail.backend.config;

import com.Minimail.backend.jwt.JwtFilter;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.CorsConfigurationSource;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;


import java.util.List;


@Configuration
public class SecurityConfig {


    private final JwtFilter jwtFilter;


    public SecurityConfig(JwtFilter jwtFilter) {

        this.jwtFilter = jwtFilter;

    }



    @Bean
    public BCryptPasswordEncoder passwordEncoder() {

        return new BCryptPasswordEncoder();

    }




    @Bean
    public CorsConfigurationSource corsConfigurationSource() {


        CorsConfiguration configuration = new CorsConfiguration();


        configuration.setAllowedOrigins(
                List.of("http://localhost:5173")
        );


        configuration.setAllowedMethods(
                List.of(
                        "GET",
                        "POST",
                        "PUT",
                        "DELETE",
                        "PATCH",
                        "OPTIONS"
                )
        );


        configuration.setAllowedHeaders(
                List.of("*")
        );


        configuration.setAllowCredentials(true);



        UrlBasedCorsConfigurationSource source =
                new UrlBasedCorsConfigurationSource();



        source.registerCorsConfiguration(
                "/**",
                configuration
        );



        return source;

    }





    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http)
            throws Exception {



        http

                .csrf(csrf -> csrf.disable())


                .cors(Customizer.withDefaults())


                .sessionManagement(session ->

                        session.sessionCreationPolicy(
                                SessionCreationPolicy.STATELESS
                        )

                )



                .authorizeHttpRequests(auth -> auth



                        // Authentication APIs
                        .requestMatchers(
                                "/api/users/register",
                                "/api/users/login"
                        )
                        .permitAll()



                        // Public resources
                        .requestMatchers(
                                "/uploads/**"
                        )
                        .permitAll()



                        // User security APIs
                        .requestMatchers(
                                "/api/users/2fa/**",
                                "/api/users/recovery-email/**"
                        )
                        .authenticated()



                        // Profile APIs
                        .requestMatchers(
                                "/api/users/profile",
                                "/api/users/profile/**"
                        )
                        .authenticated()



                        // User management
                        .requestMatchers(
                                "/api/users/**"
                        )
                        .authenticated()



                        // Mail system
                        .requestMatchers(
                                "/api/mail/**"
                        )
                        .authenticated()



                        // Future AI APIs
                        .requestMatchers(
                                "/api/ai/**"
                        )
                        .authenticated()



                        // Future Chat APIs
                        .requestMatchers(
                                "/api/chat/**"
                        )
                        .authenticated()



                        .anyRequest()
                        .permitAll()

                )



                .addFilterBefore(
                        jwtFilter,
                        UsernamePasswordAuthenticationFilter.class
                );



        return http.build();

    }

}