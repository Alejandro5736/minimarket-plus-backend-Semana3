package com.example.MiniMarketPlus_Semana3.service;

import com.example.MiniMarketPlus_Semana3.model.Usuario;
import com.example.MiniMarketPlus_Semana3.repository.UsuarioRepository;
import com.example.MiniMarketPlus_Semana3.security.JwUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.security.core.userdetails.UsernameNotFoundException;

import java.util.List;
import java.util.Optional;

@Service
public class UsuarioService {

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Autowired
    private JwUtil jwUtil;

    // Instanciamos el encriptador de contraseñas de Spring Security
    private final BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

    public List<Usuario> obtenerTodos() {
        return usuarioRepository.findAll();
    }

    public Optional<Usuario> obtenerPorUsername(String username) {
        return usuarioRepository.findByUsername(username);
    }

    // Registra un usuario nuevo encriptando su password de forma segura
    public Usuario registrarUsuario(Usuario usuario) {
        if (usuarioRepository.findByUsername(usuario.getUsername()).isPresent()) {
            throw new RuntimeException("El nombre de usuario ya está en uso.");
        }
        // Encriptación BCrypt obligatoria para Spring Security
        usuario.setPassword(passwordEncoder.encode(usuario.getPassword()));
        
        // Si no se especifica rol, asignamos CLIENTE por defecto
        if (usuario.getRole() == null || usuario.getRole().isEmpty()) {
            usuario.setRole("CLIENTE");
        } else {
            usuario.setRole(usuario.getRole().toUpperCase());
        }
        
        return usuarioRepository.save(usuario);
    }

    // Valida credenciales y genera el Token JWT
    public String autenticarYGenerarToken(String username, String password) {
        Usuario usuario = usuarioRepository.findByUsername(username)
                .orElseThrow(() -> new UsernameNotFoundException("Credenciales inválidas."));

        // Compara el password en texto plano con el hash encriptado de la BD
        if (!passwordEncoder.matches(password, usuario.getPassword())) {
            throw new RuntimeException("Credenciales inválidas.");
        }

        // Si es válido, genera y retorna su token
        return jwUtil.generateToken(usuario.getUsername());
    }
}