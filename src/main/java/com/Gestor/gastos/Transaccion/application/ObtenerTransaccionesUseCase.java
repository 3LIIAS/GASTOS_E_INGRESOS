package com.Gestor.gastos.Transaccion.application;

import com.Gestor.gastos.Transaccion.domain.Transaccion;
import com.Gestor.gastos.Transaccion.domain.TransaccionRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ObtenerTransaccionesUseCase {
    private final TransaccionRepository repository;

    public ObtenerTransaccionesUseCase(TransaccionRepository repository) {
        this.repository = repository;
    }

    public List<Transaccion> ejecutar(Long usuarioId) {
        return repository.findByUsuarioId(usuarioId);
    }
}