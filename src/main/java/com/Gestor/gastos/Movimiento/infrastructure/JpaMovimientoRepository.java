package com.Gestor.gastos.Movimiento.infrastructure;

import com.Gestor.gastos.Movimiento.domain.Movimiento;
import com.Gestor.gastos.Movimiento.domain.MovimientoRepository;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Component
public class JpaMovimientoRepository implements MovimientoRepository {

    private final SpringDataMovimientoRepository jpaRepository;

    public JpaMovimientoRepository(SpringDataMovimientoRepository jpaRepository) {
        this.jpaRepository = jpaRepository;
    }

    @Override
    public void save(Movimiento movimiento) {
        MovimientoEntity entity = new MovimientoEntity();
        entity.setId(movimiento.getId());
        entity.setDescripcion(movimiento.getDescripcion());
        entity.setImporte(movimiento.getImporte());
        entity.setCategoria(movimiento.getCategoria());
        entity.setFecha(movimiento.getFecha());
        entity.setUsuarioId(movimiento.getUsuarioId());
        jpaRepository.save(entity);
    }

    @Override
    public List<Movimiento> findByUsuarioId(Long usuarioId) {
        return jpaRepository.findByUsuarioId(usuarioId).stream()
                .map(entity -> new Movimiento(
                        entity.getId(),
                        entity.getDescripcion(),
                        entity.getImporte(),
                        entity.getCategoria(),
                        entity.getFecha(),
                        entity.getUsuarioId()))
                .collect(Collectors.toList());
    }

    @Override
    public void deleteById(Long id) {
        jpaRepository.deleteById(id);
    }

    @Override
    public Optional<Movimiento> findById(Long id) {
        return jpaRepository.findById(id)
                .map(entity -> new Movimiento(
                        entity.getId(),
                        entity.getDescripcion(),
                        entity.getImporte(),
                        entity.getCategoria(),
                        entity.getFecha(),
                        entity.getUsuarioId()));
    }
}