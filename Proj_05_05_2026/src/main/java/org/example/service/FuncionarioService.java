package org.example.service;

import org.example.model.Funcionario;
import org.example.repository.FuncionarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class FuncionarioService {

    @Autowired
    private FuncionarioRepository repository;

    public Funcionario salvar(Funcionario f) {
        return repository.save(f);
    }

    public List<Funcionario> listarTodos() {
        return repository.findAll();
    }
}