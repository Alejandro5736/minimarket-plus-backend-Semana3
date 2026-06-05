package com.example.MiniMarketPlus_Semana3.repository;

import com.example.MiniMarketPlus_Semana3.model.Role;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;

@Repository
public interface RoleRepository extends JpaRepository<Role, String> {
    
    // Mapea la búsqueda por nombre requerida tanto en ClienteService como en RoleController
    Optional<Role> findByNombre(String nombre);
}