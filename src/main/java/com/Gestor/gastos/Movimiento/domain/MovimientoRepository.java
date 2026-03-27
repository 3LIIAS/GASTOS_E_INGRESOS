package com.Gestor.gastos.Movimiento.domain;

import java.util.List;
import java.util.Optional;

public interface MovimientoRepository {

    void save(Movimiento movimiento);

    List<Movimiento> findByUsuarioId(Long usuarioId);

    void deleteById(Long id);

    Optional<Movimiento> findById(Long id);
}