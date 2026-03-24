package com.example.demo.dao;

import org.springframework.stereotype.Repository;
import com.example.demo.entity.Pedido;

@Repository
public class PedidoDaoImpl extends AbstractDao<Pedido, Long> implements PedidoDao {
}