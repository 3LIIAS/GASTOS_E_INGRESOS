package com.Gestor.gastos.Auth.domain;

import java.util.List;
import java.util.Optional;

public interface UsuarioRepository {
    void save(Usuario usuario);
    Optional<Usuario> findByEmail(String email);

    List<Usuario> findAll();
}