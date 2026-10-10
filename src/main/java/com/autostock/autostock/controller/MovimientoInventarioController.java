package com.autostock.autostock.controller;

import com.autostock.autostock.entity.MovimientoInventario;
import com.autostock.autostock.service.MovimientoInventarioService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/movimientos-inventario")
@CrossOrigin("*")
public class MovimientoInventarioController {

    private final MovimientoInventarioService service;

    public MovimientoInventarioController(
            MovimientoInventarioService service) {
        this.service = service;
    }

    @GetMapping
    public List<MovimientoInventario> listar() {
        return service.listarTodos();
    }

    @GetMapping("/{id}")
    public MovimientoInventario buscar(@PathVariable Long id) {
        return service.buscarPorId(id);
    }

    @PostMapping
    public MovimientoInventario guardar(
            @RequestBody MovimientoInventario movimiento) {
        return service.guardar(movimiento);
    }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Long id) {
        service.eliminar(id);
    }
}