package org.example.controller;

import org.example.model.Venda;
import org.example.repository.VendaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/vendas")
public class VendaController {

    @Autowired
    private VendaRepository repository;

    @PostMapping
    public Venda salvar(@RequestBody Venda v) {
        v.calcularTotal();
        return repository.save(v);
    }

    @GetMapping
    public List<Venda> listar() {
        return repository.findAll();
    }
}