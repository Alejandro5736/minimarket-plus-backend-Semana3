package com.example.MiniMarketPlus_Semana3.controller;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/minimarket/gerente")
public class GerenteController {
    @GetMapping
    public String getGerenteData() {
        return "Acceso concedido: Vista de Gerente - Acceso Total";
    }
}