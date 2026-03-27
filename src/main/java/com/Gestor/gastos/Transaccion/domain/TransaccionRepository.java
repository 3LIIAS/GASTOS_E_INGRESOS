package com.Gestor.gastos.Transaccion.domain;

import java.util.List;
import java.util.Optional;

public interface TransaccionRepository {

    void save(Transaccion Transaccion);

    List<Transaccion> findByUsuarioId(Long usuarioId);

    void deleteById(Long id);

    Optional<Transaccion> findById(Long id);
}