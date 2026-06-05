package com.example.MiniMarketPlus_Semana3.security;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

@Component
public class JwtAuthFilter extends OncePerRequestFilter {

    private final JwUtil jwUtil;

    // 💡 Quitamos la dependencia de CustomUserDetailsService para evitar el choque con la DB
    public JwtAuthFilter(JwUtil jwUtil) {
        this.jwUtil = jwUtil;
    }

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
            throws ServletException, IOException {

        String authHeader = request.getHeader("Authorization");
        String token = null;
        String username = null;

        if (authHeader != null && authHeader.startsWith("Bearer ")) {
            token = authHeader.substring(7);
            try {
                username = jwUtil.getUserFromToken(token);
            } catch (Exception e) {
                // Silencia excepciones de tokens corruptos
            }
        }

        if (username != null && SecurityContextHolder.getContext().getAuthentication() == null) {
            
            if (jwUtil.validateJwtToken(token)) {
                // 🔐 Asignación dinámica de roles según el usuario del Token (LDAP)
                List<SimpleGrantedAuthority> authorities = new ArrayList<>();
                
                if ("user1".equals(username)) {
                    authorities.add(new SimpleGrantedAuthority("ROLE_CLIENTE"));
                } else if ("user2".equals(username)) {
                    authorities.add(new SimpleGrantedAuthority("ROLE_EMPLEADO"));
                } else if ("user3".equals(username)) {
                    authorities.add(new SimpleGrantedAuthority("ROLE_GERENTE"));
                }

                // 🛠️ SOLUCIÓN: Construimos el UserDetails en memoria directamente para evitar el UsernameNotFoundException
                UserDetails userDetails = User.withUsername(username)
                        .password("") // En JWT la contraseña no es necesaria para validar la sesión activa
                        .authorities(authorities)
                        .build();

                UsernamePasswordAuthenticationToken authToken = new UsernamePasswordAuthenticationToken(
                        userDetails, null, authorities);
                
                authToken.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));
                SecurityContextHolder.getContext().setAuthentication(authToken);
            }
        }

        filterChain.doFilter(request, response);
    }
}