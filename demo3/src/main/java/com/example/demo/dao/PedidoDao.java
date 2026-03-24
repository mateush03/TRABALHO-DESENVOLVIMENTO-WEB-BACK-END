package com.example.demo.dao;

import java.util.List;
import com.example.demo.entity.Pedido;

public interface PedidoDao {
    void save(Pedido pedido);
    void update(Pedido pedido);
    void delete(Long id);
    Pedido findById(Long id);
    List<Pedido> findAll();
}