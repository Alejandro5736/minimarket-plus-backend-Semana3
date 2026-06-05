package com.example.MiniMarketPlus_Semana3.controller;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/minimarket/empleado")
public class EmpleadoController {
    @GetMapping
    public String getEmpleadoData() {
        return "Acceso concedido: Vista de Empleado (MiniMarket Plus)";
    }
}