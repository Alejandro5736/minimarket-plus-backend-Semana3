// package com.example.MiniMarketPlus_Semana3.security;

// import org.springframework.beans.factory.annotation.Autowired; // ¡Faltaba este import!
// import org.springframework.context.annotation.Bean;
// import org.springframework.context.annotation.Configuration;
// import org.springframework.core.annotation.Order; // Para ordenar las cadenas de filtros
// import org.springframework.security.config.Customizer;
// import org.springframework.security.config.annotation.web.builders.HttpSecurity;
// import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
// import org.springframework.security.web.SecurityFilterChain;
// import org.springframework.security.config.annotation.authentication.builders.AuthenticationManagerBuilder;

// @Configuration
// @EnableWebSecurity
// public class SecurityConfigLDAP {

//     @Autowired
//     public void configureGlobal(AuthenticationManagerBuilder auth) throws Exception {
//         auth
//             .ldapAuthentication()
//             .userDnPatterns("uid={0}, ou=people")
//             .contextSource()
//             .url("ldap://localhost:8080/dc=MiniMarket,dc=com");
//     } 

//     @Bean
//     @Order(2) // Evita que colisione con el filtro JWT principal
//     public SecurityFilterChain filterChain(HttpSecurity http) throws Exception { 
//         return http
//                 .authorizeHttpRequests(
//                     auth -> auth
//                              .requestMatchers("/publico").permitAll()
//                              .anyRequest().authenticated()
//                 )
//                 .formLogin(Customizer.withDefaults())
//                 .build();
//     }
// }