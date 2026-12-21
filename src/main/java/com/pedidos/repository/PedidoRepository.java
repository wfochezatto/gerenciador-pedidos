package com.pedidos.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.pedidos.model.Pedido;

public interface PedidoRepository extends JpaRepository<Pedido, Long>{
    
}
