package com.pedidos.dtos;

import com.pedidos.model.StatusPedido;

public record PedidoResponse(Long id, String cliente, StatusPedido status) {

}
