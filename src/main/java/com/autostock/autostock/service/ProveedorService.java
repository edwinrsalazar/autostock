package com.autostock.autostock.service;

import com.autostock.autostock.entity.Proveedor;
import com.autostock.autostock.repository.ProveedorRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProveedorService {

    private final ProveedorRepository repository;

    public ProveedorService(ProveedorRepository repository) {
        this.repository = repository;
    }

    public List<Proveedor> listarTodos() {
        return repository.findAll();
    }

    public Proveedor buscarPorId(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Proveedor no encontrado"));
    }

    public Proveedor guardar(Proveedor proveedor) {

        // Si el proveedor ya existe, conservamos la fecha de creación original
        if (proveedor.getId() != null) {
            Proveedor existente = repository.findById(proveedor.getId())
                    .orElseThrow(() -> new RuntimeException("Proveedor no encontrado"));

            proveedor.setFechaCreacion(existente.getFechaCreacion());
        }

        // @PrePersist establece las fechas al crear
        // @PreUpdate actualiza fechaActualizacion al editar
        return repository.save(proveedor);
    }

    public void eliminar(Long id) {
        repository.deleteById(id);
    }
}