package com.autostock.autostock.controller;

import com.autostock.autostock.entity.MarcaVehiculo;
import com.autostock.autostock.service.MarcaVehiculoService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/marcas-vehiculo")
@CrossOrigin("*")
public class MarcaVehiculoController {

    private final MarcaVehiculoService service;

    public MarcaVehiculoController(MarcaVehiculoService service) {
        this.service = service;
    }

    @GetMapping
    public List<MarcaVehiculo> listar() {
        return service.listarTodos();
    }

    @GetMapping("/{id}")
    public MarcaVehiculo buscar(@PathVariable Long id) {
        return service.buscarPorId(id);
    }

    @PostMapping
    public MarcaVehiculo guardar(@RequestBody MarcaVehiculo marca) {
        return service.guardar(marca);
    }

    @PutMapping("/{id}")
    public MarcaVehiculo actualizar(@PathVariable Long id,
                                    @RequestBody MarcaVehiculo marca) {
        marca.setId(id);
        return service.guardar(marca);
    }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Long id) {
        service.eliminar(id);
    }
}