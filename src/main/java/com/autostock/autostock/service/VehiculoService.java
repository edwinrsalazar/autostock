package com.autostock.autostock.service;

import com.autostock.autostock.entity.Vehiculo;
import com.autostock.autostock.repository.VehiculoRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class VehiculoService {

    private final VehiculoRepository repository;

    public VehiculoService(VehiculoRepository repository) {
        this.repository = repository;
    }

    public List<Vehiculo> listarTodos() {
        return repository.findAll();
    }

    public Vehiculo buscarPorId(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Vehículo no encontrado"));
    }

    public Vehiculo guardar(Vehiculo vehiculo) {
        return repository.save(vehiculo);
    }

    public void eliminar(Long id) {
        repository.deleteById(id);
    }
}