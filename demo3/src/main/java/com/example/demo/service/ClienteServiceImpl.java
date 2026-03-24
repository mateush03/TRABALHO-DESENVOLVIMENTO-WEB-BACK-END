package com.example.demo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.demo.dao.ClienteDao;
import com.example.demo.entity.Cliente;

@Service
@Transactional
public class ClienteServiceImpl implements ClienteService {

    @Autowired
    private ClienteDao dao;

    public void salvar(Cliente cliente) {
        dao.save(cliente);
    }

    public void editar(Cliente cliente) {
        dao.update(cliente);
    }

    public void excluir(Long id) {
        dao.delete(id);
    }

    @Transactional(readOnly = true)
    public Cliente buscarPorId(Long id) {
        return dao.findById(id);
    }

    @Transactional(readOnly = true)
    public List<Cliente> listar() {
        return dao.findAll();
    }
}