package com.example.MiniMarketPlus_Semana3.controller;

import com.example.MiniMarketPlus_Semana3.dto.AuthResponse;
import com.example.MiniMarketPlus_Semana3.dto.LoginRequest;
import com.example.MiniMarketPlus_Semana3.security.JwUtil;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final AuthenticationManager authenticationManager;
    private final JwUtil jwUtil;

    public AuthController(AuthenticationManager authenticationManager, JwUtil jwUtil) {
        this.authenticationManager = authenticationManager;
        this.jwUtil = jwUtil;
    }

    @PostMapping("/login")
    public AuthResponse login(@RequestBody LoginRequest loginRequest) {
        // Llama internamente al proveedor LDAP mapeado
        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(loginRequest.getUsername(), loginRequest.getPassword())
        );

        String token = jwUtil.generateToken(authentication.getName());
        return new AuthResponse(token);
    }
}