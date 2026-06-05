package com.example.MiniMarketPlus_Semana3.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
public class AppConfig {

    @Bean
    public PasswordEncoder passwordEncoder() {
        // Genera el componente criptográfico para hashear las contraseñas de los clientes de forma segura
        return new BCryptPasswordEncoder();
    }
}