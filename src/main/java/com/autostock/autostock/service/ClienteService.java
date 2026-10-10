package com.autostock.autostock.service;

import com.autostock.autostock.entity.Cliente;
import com.autostock.autostock.repository.ClienteRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ClienteService {

    private final ClienteRepository repository;

    public ClienteService(ClienteRepository repository) {
        this.repository = repository;
    }

    public List<Cliente> listarTodos() {
        return repository.findAll();
    }

    public Cliente buscarPorId(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Cliente no encontrado"));
    }

    public Cliente guardar(Cliente cliente) {

        // Crear nuevo cliente
        if (cliente.getId() == null) {
            return repository.save(cliente);
        }

        // Actualizar cliente existente
        Cliente existente = repository.findById(cliente.getId())
                .orElseThrow(() -> new RuntimeException("Cliente no encontrado"));

        existente.setTipoDocumento(cliente.getTipoDocumento());
        existente.setDocumento(cliente.getDocumento());
        existente.setNombres(cliente.getNombres());
        existente.setApellidos(cliente.getApellidos());
        existente.setTelefono(cliente.getTelefono());
        existente.setCorreo(cliente.getCorreo());
        existente.setDireccion(cliente.getDireccion());
        existente.setCiudad(cliente.getCiudad());
        existente.setEstado(cliente.getEstado());

        return repository.save(existente);
    }

    public void eliminar(Long id) {
        repository.deleteById(id);
    }
}