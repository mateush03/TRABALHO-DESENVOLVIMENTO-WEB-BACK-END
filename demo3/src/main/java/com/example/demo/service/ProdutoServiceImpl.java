package com.example.demo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.demo.dao.ProdutoDao;
import com.example.demo.entity.Produto;

@Service
@Transactional
public class ProdutoServiceImpl implements ProdutoService {

    @Autowired
    private ProdutoDao dao;

    public void salvar(Produto produto) {
        dao.save(produto);
    }

    public void editar(Produto produto) {
        dao.update(produto);
    }

    public void excluir(Long id) {
        dao.delete(id);
    }

    @Transactional(readOnly = true)
    public Produto buscarPorId(Long id) {
        return dao.findById(id);
    }

    @Transactional(readOnly = true)
    public List<Produto> listar() {
        return dao.findAll();
    }
}