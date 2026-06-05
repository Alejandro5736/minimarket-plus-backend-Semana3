package com.example.MiniMarketPlus_Semana3.service;

import com.example.MiniMarketPlus_Semana3.model.Role;
import com.example.MiniMarketPlus_Semana3.repository.RoleRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class RoleService {

    @Autowired
    private RoleRepository roleRepository;

    public List<Role> obtenerTodos() {
        return roleRepository.findAll();
    }

    public Optional<Role> obtenerPorNombre(String nombre) {
        return roleRepository.findByNombre(nombre);
    }

    public Role guardar(Role role) {
        return roleRepository.save(role);
    }

    public void eliminar(String nombre) {
        roleRepository.deleteById(nombre);
    }
}