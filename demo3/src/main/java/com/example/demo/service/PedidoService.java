package com.example.demo.service;

import java.util.List;
import com.example.demo.entity.Pedido;

public interface PedidoService {
    void salvar(Pedido pedido);
    void excluir(Long id);
    Pedido buscarPorId(Long id);
    List<Pedido> listar();
}