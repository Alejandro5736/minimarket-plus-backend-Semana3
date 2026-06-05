package com.example.MiniMarketPlus_Semana3.model;

public class Cliente {
    private Long id;
    private String nombre;
    private String rut;
    private String email;

    public Cliente() {}

    public Cliente(Long id, String nombre, String rut, String email) {
        this.id = id;
        this.nombre = nombre;
        this.rut = rut;
        this.email = email;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public String getRut() { return rut; }
    public void setRut(String rut) { this.rut = rut; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
}