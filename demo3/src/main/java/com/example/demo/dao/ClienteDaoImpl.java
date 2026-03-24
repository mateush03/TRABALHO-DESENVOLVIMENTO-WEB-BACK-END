package com.example.demo.dao;

import org.springframework.stereotype.Repository;
import com.example.demo.entity.Cliente;

@Repository
public class ClienteDaoImpl extends AbstractDao<Cliente, Long> implements ClienteDao {
}