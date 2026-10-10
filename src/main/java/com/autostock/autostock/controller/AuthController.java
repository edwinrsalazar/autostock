package com.autostock.autostock.controller;

import com.autostock.autostock.dto.LoginRequest;
import com.autostock.autostock.dto.LoginResponse;
import com.autostock.autostock.entity.Usuario;
import com.autostock.autostock.repository.UsuarioRepository;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin("*")
public class AuthController {

    private final UsuarioRepository usuarioRepository;
    private final PasswordEncoder passwordEncoder;

    public AuthController(
            UsuarioRepository usuarioRepository,
            PasswordEncoder passwordEncoder) {
        this.usuarioRepository = usuarioRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginRequest request) {

        Usuario usuario = usuarioRepository
                .findByUsername(request.getUsername())
                .orElse(null);

        if (usuario == null) {
            return ResponseEntity
                    .status(HttpStatus.UNAUTHORIZED)
                    .body("Usuario o contraseña incorrectos");
        }

        if (!usuario.getEstado()) {
            return ResponseEntity
                    .status(HttpStatus.UNAUTHORIZED)
                    .body("El usuario se encuentra inactivo");
        }

        if (!passwordEncoder.matches(
                request.getContrasena(),
                usuario.getContrasena())) {

            return ResponseEntity
                    .status(HttpStatus.UNAUTHORIZED)
                    .body("Usuario o contraseña incorrectos");
        }

        return ResponseEntity.ok(
                new LoginResponse(
                        "Inicio de sesión exitoso",
                        usuario.getUsername(),
                        usuario.getRol().getNombre()
                )
        );
    }
}