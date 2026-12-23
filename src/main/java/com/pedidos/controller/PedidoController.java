package com.pedidos.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PatchMapping;

import com.pedidos.dtos.PedidoRequest;
import com.pedidos.dtos.PedidoResponse;
import com.pedidos.model.StatusPedido;
import com.pedidos.service.PedidoService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/pedidos")

public class PedidoController {
    private PedidoService pedidoService;

    public PedidoController(PedidoService pedidoService) {
        this.pedidoService = pedidoService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public PedidoResponse criarPedido(@Valid @RequestBody PedidoRequest pedidoRequest) {
        return pedidoService.criarPedido(pedidoRequest);
    }

    @GetMapping
    public List<PedidoResponse> listarPedidos() {
        return pedidoService.listarPedidos();
    }

    @GetMapping("/{id}")
    public PedidoResponse buscarPedido(@PathVariable Long id) {
        return pedidoService.buscarPedido(id);
    }

    @PatchMapping("/{id}/status")
    public PedidoResponse atualizarStatusPedido(@PathVariable Long id, @RequestBody StatusPedido status) {
        return pedidoService.atualizarStatusPedido(id, status);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deletarPedido(@PathVariable Long id) {
        pedidoService.deletarPedido(id);
    }
}
