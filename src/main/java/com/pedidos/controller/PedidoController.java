package com.pedidos.controller;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.pedidos.dtos.PedidoRequest;
import com.pedidos.dtos.PedidoResponse;
import com.pedidos.service.PedidoService;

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
