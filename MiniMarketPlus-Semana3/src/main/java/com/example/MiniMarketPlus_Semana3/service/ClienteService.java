package com.example.MiniMarketPlus_Semana3.service;

import com.example.MiniMarketPlus_Semana3.model.Cliente;
import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.List;

@Service
public class ClienteService {

    private final List<Cliente> clientes = new ArrayList<>();

    public ClienteService() {
        clientes.add(new Cliente(1L, "Juan Pérez", "12.345.678-9", "juan@minimarket.cl"));
        clientes.add(new Cliente(2L, "María Ortega", "18.765.432-1", "maria@minimarket.cl"));
    }

    public List<Cliente> obtenerTodos() {
        return clientes;
    }

    public Cliente guardar(Cliente cliente) {
        cliente.setId((long) (clientes.size() + 1));
        clientes.add(cliente);
        return cliente;
    }
}