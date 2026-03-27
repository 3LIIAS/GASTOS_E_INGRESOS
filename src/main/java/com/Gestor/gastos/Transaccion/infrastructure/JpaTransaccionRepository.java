package com.Gestor.gastos.Transaccion.infrastructure;

import com.Gestor.gastos.Transaccion.domain.Transaccion;
import com.Gestor.gastos.Transaccion.domain.TransaccionRepository;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Component
public class JpaTransaccionRepository implements TransaccionRepository {

    private final SpringDataTransaccionRepository jpaRepository;

    public JpaTransaccionRepository(SpringDataTransaccionRepository jpaRepository) {
        this.jpaRepository = jpaRepository;
    }

    @Override
    public void save(Transaccion Transaccion) {
        TransaccionEntity entity = new TransaccionEntity();
        entity.setId(Transaccion.getId());
        entity.setDescripcion(Transaccion.getDescripcion());
        entity.setImporte(Transaccion.getImporte());
        entity.setCategoria(Transaccion.getCategoria());
        entity.setFecha(Transaccion.getFecha());
        entity.setUsuarioId(Transaccion.getUsuarioId());
        jpaRepository.save(entity);
    }

    @Override
    public List<Transaccion> findByUsuarioId(Long usuarioId) {
        return jpaRepository.findByUsuarioId(usuarioId).stream()
                .map(entity -> new Transaccion(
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
    public Optional<Transaccion> findById(Long id) {
        return jpaRepository.findById(id)
                .map(entity -> new Transaccion(
                        entity.getId(),
                        entity.getDescripcion(),
                        entity.getImporte(),
                        entity.getCategoria(),
                        entity.getFecha(),
                        entity.getUsuarioId()));
    }
}