package org.example.controller;
import org.example.service.FuncionarioService;
import org.example.model.Funcionario;
import org.example.repository.FuncionarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/funcionarios")
public class FuncionarioController {

    @Autowired
    private FuncionarioRepository repository;

    @PostMapping
    public Funcionario salvar(@RequestBody Funcionario f) {
        return repository.save(f);
    }

    @GetMapping
    public List<Funcionario> listar() {
        return repository.findAll();
    }
}