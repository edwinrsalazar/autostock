package com.autostock.autostock.service;

import com.autostock.autostock.entity.ProductoVehiculo;
import com.autostock.autostock.repository.ProductoVehiculoRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductoVehiculoService {

    private final ProductoVehiculoRepository repository;

    public ProductoVehiculoService(ProductoVehiculoRepository repository) {
        this.repository = repository;
    }

    public List<ProductoVehiculo> listarTodos() {
        return repository.findAll();
    }

    public ProductoVehiculo buscarPorId(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Relación producto-vehículo no encontrada"));
    }

    public ProductoVehiculo guardar(ProductoVehiculo productoVehiculo) {
        return repository.save(productoVehiculo);
    }

    public void eliminar(Long id) {
        repository.deleteById(id);
    }
}