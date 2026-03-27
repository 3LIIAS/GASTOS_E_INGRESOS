package com.Gestor.gastos.Auth.application;

import com.Gestor.gastos.Auth.domain.PasswordEncoderPort;
import com.Gestor.gastos.Auth.domain.Usuario;
import com.Gestor.gastos.Auth.domain.UsuarioRepository;

import java.util.Optional;

public class LoginUseCase {
    private final UsuarioRepository repository;
    private final PasswordEncoderPort passwordEncoder;

    public LoginUseCase(UsuarioRepository repository, PasswordEncoderPort passwordEncoder) {
        this.repository = repository;
        this.passwordEncoder = passwordEncoder;
    }

    public Optional<Usuario> ejecutar(String email, String password) {
        return repository.findByEmail(email)
                .filter(user -> passwordEncoder.matches(password, user.getPassword()));
    }
}