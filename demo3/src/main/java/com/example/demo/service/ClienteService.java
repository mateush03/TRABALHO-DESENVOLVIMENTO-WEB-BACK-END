package com.example.demo.service;

import java.util.List;
import com.example.demo.entity.Cliente;

public interface ClienteService {
    void salvar(Cliente cliente);
    void editar(Cliente cliente);
    void excluir(Long id);
    Cliente buscarPorId(Long id);
    List<Cliente> listar();
}