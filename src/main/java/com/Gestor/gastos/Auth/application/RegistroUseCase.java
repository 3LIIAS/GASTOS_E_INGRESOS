package com.Gestor.gastos.Auth.application;

import com.Gestor.gastos.Auth.domain.PasswordEncoderPort;
import com.Gestor.gastos.Auth.domain.Role;
import com.Gestor.gastos.Auth.domain.Usuario;
import com.Gestor.gastos.Auth.domain.UsuarioRepository;

import java.util.List;

public class RegistroUseCase {
    private final UsuarioRepository repository;
    private final PasswordEncoderPort passwordEncoder;

    public RegistroUseCase(UsuarioRepository repository, PasswordEncoderPort passwordEncoder) {
        this.repository = repository;
        this.passwordEncoder = passwordEncoder;
    }

    public void ejecutar(String email, String password, Role role) {

        String passwordEncrypted = passwordEncoder.encode(password);
        Usuario usuario = new Usuario(null, email, passwordEncrypted, role);
        repository.save(usuario);
    }

    public List<Usuario> obtenerTodos() {
        return repository.findAll();
    }
}