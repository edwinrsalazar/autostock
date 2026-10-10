package com.autostock.autostock.controller;

import com.autostock.autostock.entity.Compra;
import com.autostock.autostock.service.CompraService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/compras")
@CrossOrigin("*")
public class CompraController {

    private final CompraService service;

    public CompraController(CompraService service) {
        this.service = service;
    }

    @GetMapping
    public List<Compra> listar() {
        return service.listarTodos();
    }

    @GetMapping("/{id}")
    public Compra buscar(@PathVariable Long id) {
        return service.buscarPorId(id);
    }

    @PostMapping
    public Compra guardar(@RequestBody Compra compra) {
        return service.guardar(compra);
    }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Long id) {
        service.eliminar(id);
    }
}