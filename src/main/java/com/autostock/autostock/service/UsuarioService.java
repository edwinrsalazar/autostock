package com.autostock.autostock.service;

import com.autostock.autostock.entity.Usuario;
import com.autostock.autostock.repository.UsuarioRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class UsuarioService {

    private final UsuarioRepository repository;
    private final PasswordEncoder passwordEncoder;

    public UsuarioService(
            UsuarioRepository repository,
            PasswordEncoder passwordEncoder) {
        this.repository = repository;
        this.passwordEncoder = passwordEncoder;
    }

    public List<Usuario> listarTodos() {
        return repository.findAll();
    }

    public Optional<Usuario> buscarPorId(Long id) {
        return repository.findById(id);
    }

    public Usuario guardar(Usuario usuario) {

        // =========================
        // USUARIO NUEVO
        // =========================
        if (usuario.getId() == null) {

            if (usuario.getContrasena() != null &&
                    !usuario.getContrasena().isBlank()) {

                usuario.setContrasena(
                        passwordEncoder.encode(usuario.getContrasena())
                );
            }

            return repository.save(usuario);
        }

        // =========================
        // USUARIO EXISTENTE
        // =========================
        Usuario usuarioExistente = repository.findById(usuario.getId())
                .orElseThrow(() ->
                        new RuntimeException("Usuario no encontrado")
                );

        // Actualizamos únicamente los datos
        // que vienen del formulario.
        usuarioExistente.setNombres(usuario.getNombres());
        usuarioExistente.setApellidos(usuario.getApellidos());
        usuarioExistente.setDocumento(usuario.getDocumento());
        usuarioExistente.setCorreo(usuario.getCorreo());
        usuarioExistente.setUsername(usuario.getUsername());
        usuarioExistente.setTelefono(usuario.getTelefono());
        usuarioExistente.setRol(usuario.getRol());
        usuarioExistente.setEstado(usuario.getEstado());

        // =========================
        // CONTRASEÑA
        // =========================
        // Si viene vacía, conservamos la actual.
        if (usuario.getContrasena() != null &&
                !usuario.getContrasena().isBlank()) {

            usuarioExistente.setContrasena(
                    passwordEncoder.encode(usuario.getContrasena())
            );
        }

        // No modificamos fechaCreacion.
        // @PreUpdate actualizará fechaActualizacion.

        return repository.save(usuarioExistente);
    }

    public void eliminar(Long id) {
        repository.deleteById(id);
    }
}