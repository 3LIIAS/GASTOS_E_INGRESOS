package com.Gestor.gastos.Movimiento.application;

import com.Gestor.gastos.Movimiento.domain.Movimiento;
import com.Gestor.gastos.Movimiento.domain.MovimientoRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class ObtenerMovimientosUseCase {
    private final MovimientoRepository repository;

    public ObtenerMovimientosUseCase(MovimientoRepository repository) {
        this.repository = repository;
    }

    public List<Movimiento> ejecutar(Long usuarioId) {
        return repository.findByUsuarioId(usuarioId);
    }
}