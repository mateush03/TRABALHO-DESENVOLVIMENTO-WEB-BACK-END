package com.example.demo.dao;

import java.util.List;
import com.example.demo.entity.Cliente;

public interface ClienteDao {
    void save(Cliente cliente);
    void update(Cliente cliente);
    void delete(Long id);
    Cliente findById(Long id);
    List<Cliente> findAll();
}