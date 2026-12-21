package com.pedidos.service;
import org.springframework.stereotype.Service;

import com.pedidos.dtos.PedidoRequest;
import com.pedidos.dtos.PedidoResponse;
import com.pedidos.model.Pedido;
import com.pedidos.model.StatusPedido;

@Service
public class PedidoService {
    public PedidoResponse criarPedido(PedidoRequest pedidoRequest) {
        
        Pedido pedido = new Pedido(
            pedidoRequest.getCliente(),
            StatusPedido.EM_ANDAMENTO
        );

        return new PedidoResponse(
            "Pedido Recebido",
            pedidoRequest.getCliente()
        );
    }


}
