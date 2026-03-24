package com.example.demo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.demo.dao.PedidoDao;
import com.example.demo.entity.Pedido;

@Service
@Transactional
public class PedidoServiceImpl implements PedidoService {

    @Autowired
    private PedidoDao dao;

    public void salvar(Pedido pedido) {
        dao.save(pedido);
    }

    public void excluir(Long id) {
        dao.delete(id);
    }

    @Transactional(readOnly = true)
    public Pedido buscarPorId(Long id) {
        return dao.findById(id);
    }

    @Transactional(readOnly = true)
    public List<Pedido> listar() {
        return dao.findAll();
    }
}