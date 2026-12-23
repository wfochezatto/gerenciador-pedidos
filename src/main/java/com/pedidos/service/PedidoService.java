package com.pedidos.service;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.pedidos.dtos.PedidoRequest;
import com.pedidos.dtos.PedidoResponse;
import com.pedidos.model.Pedido;
import com.pedidos.model.StatusPedido;
import com.pedidos.repository.PedidoRepository;

@Service
public class PedidoService {

    private final PedidoRepository pedidoRepository;

    public PedidoService(PedidoRepository pedidoRepository) {
        this.pedidoRepository = pedidoRepository;
    }

    public PedidoResponse criarPedido(PedidoRequest pedidoRequest ) {
        
        Pedido pedido = new Pedido(
            pedidoRequest.getCliente(),
            StatusPedido.EM_ANDAMENTO
        );

        Pedido pedidoSalvo = pedidoRepository.save(pedido);
        return paraResponse(pedidoSalvo);
    }

    public List<PedidoResponse> listarPedidos() {
        return pedidoRepository.findAll()
        .stream()
        .map(this::paraResponse)
        .toList();
    }

    public PedidoResponse buscarPedido(Long id) {
        Pedido pedido = pedidoRepository.findById(id)
            .orElseThrow(() -> new ResponseStatusException(
                HttpStatus.NOT_FOUND,
                "Pedido não encontrado"
            ));

        return paraResponse(pedido);
    }

    private PedidoResponse paraResponse(Pedido pedido) {
        return new PedidoResponse(
            pedido.getId(),
            pedido.getCliente(),
            pedido.getStatus()
        );
    }
    public PedidoResponse atualizarStatusPedido(Long id, StatusPedido status) {
        Pedido pedido = pedidoRepository.findById(id)
            .orElseThrow(() -> new ResponseStatusException(
                HttpStatus.NOT_FOUND,
                "Pedido não encontrado"
            ));

        pedido.setStatus(status);
        return paraResponse(pedidoRepository.save(pedido));
    }

    public void deletarPedido(Long id){
        Pedido pedido = pedidoRepository.findById(id)
            .orElseThrow(() -> new ResponseStatusException(
                HttpStatus.NOT_FOUND,
                "Pedido não encontrado"
            ));

        pedidoRepository.delete(pedido);
    }
}
