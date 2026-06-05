package com.example.MiniMarketPlus_Semana3.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "roles")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Role {

    @Id
    private String nombre;
    
    // Se elimina por completo la colección de "clientes" 
    // para alinearse a tu estructura real de Usuarios.
}