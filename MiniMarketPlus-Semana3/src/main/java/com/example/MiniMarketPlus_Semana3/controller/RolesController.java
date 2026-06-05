package com.example.MiniMarketPlus_Semana3.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.List;

@RestController
@RequestMapping("/api")
public class RolesController {

    @GetMapping("/roles")
    public List<String> listarRoles() {
        return List.of("ROLE_CLIENTE", "ROLE_EMPLEADO", "ROLE_GERENTE");
    }
}