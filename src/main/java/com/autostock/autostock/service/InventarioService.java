package com.autostock.autostock.service;

import com.autostock.autostock.entity.Inventario;
import com.autostock.autostock.repository.InventarioRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class InventarioService {

    private final InventarioRepository repository;

    public InventarioService(InventarioRepository repository) {
        this.repository = repository;
    }

    public List<Inventario> listarTodos() {
        return repository.findAll();
    }

    public Inventario buscarPorId(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Registro de inventario no encontrado"));
    }

    public Inventario guardar(Inventario inventario) {

        // Si el registro ya existe, conservamos la fecha de creación original
        if (inventario.getId() != null) {
            Inventario existente = repository.findById(inventario.getId())
                    .orElseThrow(() -> new RuntimeException("Registro de inventario no encontrado"));

            inventario.setFechaCreacion(existente.getFechaCreacion());
        }

        // @PrePersist establece las fechas al crear
        // @PreUpdate actualiza fechaActualizacion al editar
        return repository.save(inventario);
    }

    public void eliminar(Long id) {
        repository.deleteById(id);
    }
}