package com.example.pedidos.controller;

import com.example.pedidos.dtos.PedidoRequest;
import com.example.pedidos.dtos.PedidoResponse;
import com.example.pedidos.service.PedidoService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/pedidos")

public class PedidoController {
    private PedidoService pedidoService;

    public PedidoController(PedidoService pedidoService) {
        this.pedidoService = pedidoService;
    }

    @PostMapping
    public PedidoResponse criarPedido(@RequestBody PedidoRequest pedidoRequest) {
        return pedidoService.criarPedido(pedidoRequest);
    }
}
