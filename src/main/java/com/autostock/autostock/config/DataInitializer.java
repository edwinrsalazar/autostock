package com.autostock.autostock.config;

import com.autostock.autostock.entity.Rol;
import com.autostock.autostock.entity.Usuario;
import com.autostock.autostock.repository.RolRepository;
import com.autostock.autostock.repository.UsuarioRepository;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
public class DataInitializer implements CommandLineRunner {

    private final RolRepository rolRepository;
    private final UsuarioRepository usuarioRepository;
    private final PasswordEncoder passwordEncoder;

    @Value("${app.admin.username}")
    private String adminUsername;

    @Value("${app.admin.password}")
    private String adminPassword;

    public DataInitializer(
            RolRepository rolRepository,
            UsuarioRepository usuarioRepository,
            PasswordEncoder passwordEncoder) {

        this.rolRepository = rolRepository;
        this.usuarioRepository = usuarioRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public void run(String... args) {

        Rol rolAdmin = rolRepository.findAll()
                .stream()
                .filter(rol -> "ADMIN".equalsIgnoreCase(rol.getNombre()))
                .findFirst()
                .orElseGet(() -> {

                    Rol nuevoRol = new Rol();
                    nuevoRol.setNombre("ADMIN");
                    nuevoRol.setDescripcion("Administrador del sistema");
                    nuevoRol.setEstado(true);

                    return rolRepository.save(nuevoRol);
                });

        Usuario usuarioAdmin = usuarioRepository.findAll()
                .stream()
                .filter(usuario ->
                        usuario.getUsername() != null &&
                                usuario.getUsername().equalsIgnoreCase(adminUsername))
                .findFirst()
                .orElse(null);

        if (usuarioAdmin == null) {

            usuarioAdmin = new Usuario();

            usuarioAdmin.setNombres("Administrador");
            usuarioAdmin.setApellidos("AutoStock");
            usuarioAdmin.setDocumento("AUTOSTOCK-ADMIN");
            usuarioAdmin.setCorreo("admin@autostock.com");
            usuarioAdmin.setUsername(adminUsername);
            usuarioAdmin.setContrasena(
                    passwordEncoder.encode(adminPassword)
            );
            usuarioAdmin.setTelefono("0000000000");
            usuarioAdmin.setRol(rolAdmin);
            usuarioAdmin.setEstado(true);

            usuarioRepository.save(usuarioAdmin);

            System.out.println(
                    "Usuario administrador creado correctamente."
            );

        } else {

            usuarioAdmin.setRol(rolAdmin);
            usuarioAdmin.setEstado(true);

            if (!passwordEncoder.matches(
                    adminPassword,
                    usuarioAdmin.getContrasena())) {

                usuarioAdmin.setContrasena(
                        passwordEncoder.encode(adminPassword)
                );
            }

            usuarioRepository.save(usuarioAdmin);

            System.out.println(
                    "Usuario administrador verificado correctamente."
            );
        }
    }
}