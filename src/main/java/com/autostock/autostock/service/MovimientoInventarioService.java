package com.autostock.autostock.service;

import com.autostock.autostock.entity.MovimientoInventario;
import com.autostock.autostock.repository.MovimientoInventarioRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class MovimientoInventarioService {

    private final MovimientoInventarioRepository repository;

    public MovimientoInventarioService(MovimientoInventarioRepository repository) {
        this.repository = repository;
    }

    public List<MovimientoInventario> listarTodos() {
        return repository.findAll();
    }

    public MovimientoInventario buscarPorId(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Movimiento no encontrado"));
    }

    public MovimientoInventario guardar(MovimientoInventario movimiento) {

        if (movimiento.getFechaMovimiento() == null) {
            movimiento.setFechaMovimiento(LocalDateTime.now());
        }

        return repository.save(movimiento);
    }

    public void eliminar(Long id) {
        repository.deleteById(id);
    }
}