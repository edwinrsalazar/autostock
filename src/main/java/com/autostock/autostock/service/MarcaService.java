package com.autostock.autostock.service;

import com.autostock.autostock.entity.Marca;
import com.autostock.autostock.repository.MarcaRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MarcaService {

    private final MarcaRepository repository;

    public MarcaService(MarcaRepository repository) {
        this.repository = repository;
    }

    public List<Marca> listarTodos() {
        return repository.findAll();
    }

    public Marca buscarPorId(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Marca no encontrada"));
    }

    public Marca guardar(Marca marca) {

        // Si la marca ya existe, conservamos la fecha de creación original
        if (marca.getId() != null) {
            Marca existente = repository.findById(marca.getId())
                    .orElseThrow(() -> new RuntimeException("Marca no encontrada"));

            marca.setFechaCreacion(existente.getFechaCreacion());
        }

        // @PrePersist establece las fechas al crear
        // @PreUpdate actualiza fechaActualizacion al editar
        return repository.save(marca);
    }

    public void eliminar(Long id) {
        repository.deleteById(id);
    }
}