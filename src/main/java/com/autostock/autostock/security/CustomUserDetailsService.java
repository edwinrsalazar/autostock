package com.autostock.autostock.security;

import com.autostock.autostock.entity.Usuario;
import com.autostock.autostock.repository.UsuarioRepository;

import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class CustomUserDetailsService implements UserDetailsService {

    private final UsuarioRepository usuarioRepository;

    public CustomUserDetailsService(UsuarioRepository usuarioRepository) {
        this.usuarioRepository = usuarioRepository;
    }

    @Override
    public UserDetails loadUserByUsername(String username)
            throws UsernameNotFoundException {

        Usuario usuario = usuarioRepository.findAll()
                .stream()
                .filter(u -> u.getUsername().equalsIgnoreCase(username))
                .findFirst()
                .orElseThrow(() ->
                        new UsernameNotFoundException(
                                "Usuario no encontrado: " + username
                        )
                );

        if (usuario.getEstado() == null || !usuario.getEstado()) {
            throw new UsernameNotFoundException(
                    "El usuario se encuentra inactivo"
            );
        }

        String rol = usuario.getRol() != null
                ? usuario.getRol().getNombre()
                : "USUARIO";

        return User.builder()
                .username(usuario.getUsername())
                .password(usuario.getContrasena())
                .authorities(
                        new SimpleGrantedAuthority("ROLE_" + rol)
                )
                .build();
    }
}