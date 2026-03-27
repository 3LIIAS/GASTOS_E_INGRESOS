package com.Gestor.gastos.Auth.infrastructure;

import com.Gestor.gastos.Auth.domain.Usuario;
import com.Gestor.gastos.Auth.domain.UsuarioRepository;
import com.Gestor.gastos.Auth.domain.Role;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Component
public class JpaUsuarioRepository implements UsuarioRepository {

    private final SpringDataUsuarioRepository jpaRepository;

    public JpaUsuarioRepository(SpringDataUsuarioRepository jpaRepository) {
        this.jpaRepository = jpaRepository;
    }

    @Override
    public void save(Usuario usuario) {
        UsuarioEntity entity = new UsuarioEntity();
        entity.setId(usuario.getId());
        entity.setEmail(usuario.getEmail());
        entity.setPassword(usuario.getPassword());


        if (usuario.getRole() != null) {
            entity.setRole(usuario.getRole().name());
        }

        jpaRepository.save(entity);
    }

    @Override
    public Optional<Usuario> findByEmail(String email) {
        return jpaRepository.findByEmail(email)
                .map(entity -> new Usuario(
                        entity.getId(),
                        entity.getEmail(),
                        entity.getPassword(),

                        Role.valueOf(entity.getRole())
                ));
    }

    @Override
    public List<Usuario> findAll() {
        return jpaRepository.findAll().stream()
                .map(entity -> new Usuario(
                        entity.getId(),
                        entity.getEmail(),
                        entity.getPassword(),

                        Role.valueOf(entity.getRole())
                ))
                .collect(Collectors.toList());
    }


    public Optional<Usuario> findById(Long id) {
        return jpaRepository.findById(id)
                .map(entity -> new Usuario(
                        entity.getId(),
                        entity.getEmail(),
                        entity.getPassword(),
                        Role.valueOf(entity.getRole())
                ));
    }
}