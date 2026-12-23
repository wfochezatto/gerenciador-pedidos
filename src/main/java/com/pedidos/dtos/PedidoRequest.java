package com.pedidos.dtos;

import jakarta.validation.constraints.NotBlank;

public class PedidoRequest {

    @NotBlank(message = "O campo cliente é obrigatório.")
    private String cliente;

    public String getCliente() {
        return cliente;
    }

    public void setCliente(String cliente) {
        this.cliente = cliente;
    }
}
