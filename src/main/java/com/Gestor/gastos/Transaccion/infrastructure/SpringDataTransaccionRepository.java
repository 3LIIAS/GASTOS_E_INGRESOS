package com.Gestor.gastos.Transaccion.infrastructure;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface SpringDataTransaccionRepository extends JpaRepository<TransaccionEntity, Long> {
    List<TransaccionEntity> findByUsuarioId(Long usuarioId);
}