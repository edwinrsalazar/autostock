package com.autostock.autostock.service;

import com.autostock.autostock.entity.MarcaVehiculo;
import com.autostock.autostock.repository.MarcaVehiculoRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MarcaVehiculoService {

    private final MarcaVehiculoRepository repository;

    public MarcaVehiculoService(MarcaVehiculoRepository repository) {
        this.repository = repository;
    }

    public List<MarcaVehiculo> listarTodos() {
        return repository.findAll();
    }

    public MarcaVehiculo buscarPorId(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Marca de vehículo no encontrada"));
    }

    public MarcaVehiculo guardar(MarcaVehiculo marcaVehiculo) {
        return repository.save(marcaVehiculo);
    }

    public void eliminar(Long id) {
        repository.deleteById(id);
    }
}