package com.example.pedidos.service;
import com.example.pedidos.dtos.PedidoRequest;
import com.example.pedidos.dtos.PedidoResponse;
import org.springframework.stereotype.Service;

@Service
public class PedidoService {
    public PedidoResponse criarPedido(PedidoRequest pedidoRequest) {
        // Lógica para criar um pedido com base no pedidoRequest
        // Aqui você pode adicionar a lógica de persistência, validação, etc.
        // Por enquanto, vamos apenas retornar um PedidoResponse vazio.
        return new PedidoResponse(
            "Pedido Recebido",
            pedidoRequest.getCliente()
        );
    }


}
