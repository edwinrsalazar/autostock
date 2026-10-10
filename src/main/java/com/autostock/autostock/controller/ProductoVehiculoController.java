package com.autostock.autostock.controller;

import com.autostock.autostock.entity.ProductoVehiculo;
import com.autostock.autostock.service.ProductoVehiculoService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/productos-vehiculos")
@CrossOrigin("*")
public class ProductoVehiculoController {

    private final ProductoVehiculoService service;

    public ProductoVehiculoController(ProductoVehiculoService service) {
        this.service = service;
    }

    @GetMapping
    public List<ProductoVehiculo> listar() {
        return service.listarTodos();
    }

    @GetMapping("/{id}")
    public ProductoVehiculo buscar(@PathVariable Long id) {
        return service.buscarPorId(id);
    }

    @PostMapping
    public ProductoVehiculo guardar(
            @RequestBody ProductoVehiculo productoVehiculo) {
        return service.guardar(productoVehiculo);
    }

    @PutMapping("/{id}")
    public ProductoVehiculo actualizar(
            @PathVariable Long id,
            @RequestBody ProductoVehiculo productoVehiculo) {

        productoVehiculo.setId(id);
        return service.guardar(productoVehiculo);
    }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Long id) {
        service.eliminar(id);
    }
}