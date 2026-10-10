package com.autostock.autostock.service;

import com.autostock.autostock.entity.Categoria;
import com.autostock.autostock.repository.CategoriaRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CategoriaService {

    private final CategoriaRepository repository;

    public CategoriaService(CategoriaRepository repository) {
        this.repository = repository;
    }

    public List<Categoria> listarTodos() {
        return repository.findAll();
    }

    public Categoria buscarPorId(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Categoría no encontrada"));
    }

    public Categoria guardar(Categoria categoria) {

        // Si la categoría ya existe, conservamos la fecha de creación original
        if (categoria.getId() != null) {
            Categoria existente = repository.findById(categoria.getId())
                    .orElseThrow(() -> new RuntimeException("Categoría no encontrada"));

            categoria.setFechaCreacion(existente.getFechaCreacion());
        }

        // @PrePersist establece las fechas al crear
        // @PreUpdate actualiza fechaActualizacion al editar
        return repository.save(categoria);
    }

    public void eliminar(Long id) {
        repository.deleteById(id);
    }
}