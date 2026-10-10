package com.autostock.autostock.service;

import com.autostock.autostock.entity.Producto;
import com.autostock.autostock.repository.ProductoRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductoService {

    private final ProductoRepository repository;

    public ProductoService(ProductoRepository repository) {
        this.repository = repository;
    }

    public List<Producto> listarTodos() {
        return repository.findAll();
    }

    public Producto buscarPorId(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Producto no encontrado"));
    }

    public Producto guardar(Producto producto) {

        // Si el producto ya existe, conservamos la fecha de creación original
        if (producto.getId() != null) {
            Producto existente = repository.findById(producto.getId())
                    .orElseThrow(() -> new RuntimeException("Producto no encontrado"));

            producto.setFechaCreacion(existente.getFechaCreacion());
        }

        // @PrePersist se encargará de las fechas al crear
        // @PreUpdate se encargará de actualizar fechaActualizacion al editar
        return repository.save(producto);
    }

    public void eliminar(Long id) {
        repository.deleteById(id);
    }
}