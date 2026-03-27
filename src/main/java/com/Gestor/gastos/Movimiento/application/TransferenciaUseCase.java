package com.Gestor.gastos.Movimiento.application;

import com.Gestor.gastos.Movimiento.domain.Categoria;
import com.Gestor.gastos.Movimiento.domain.Movimiento;
import com.Gestor.gastos.Movimiento.domain.MovimientoRepository;
import com.Gestor.gastos.Auth.infrastructure.SpringDataUsuarioRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;

@Service
public class TransferenciaUseCase {

    private final MovimientoRepository movimientoRepository;
    private final SpringDataUsuarioRepository usuarioRepository;

    public TransferenciaUseCase(MovimientoRepository movimientoRepository, SpringDataUsuarioRepository usuarioRepository) {
        this.movimientoRepository = movimientoRepository;
        this.usuarioRepository = usuarioRepository;
    }

    @Transactional
    public void ejecutar(Long emisorId, Long receptorId, Double importe, String nombreEmisor) {


        String nombreReceptor = usuarioRepository.findById(receptorId)
                .map(usuario -> usuario.getEmail())
                .orElse("Usuario desconocido");


        Movimiento gasto = new Movimiento(
                null,
                "Transferencia enviada a: " + nombreReceptor,
                importe,
                Categoria.GASTO,
                LocalDate.now(),
                emisorId
        );
        movimientoRepository.save(gasto);


        Movimiento ingreso = new Movimiento(
                null,
                "Transferencia recibida de: " + nombreEmisor,
                importe,
                Categoria.INGRESO,
                LocalDate.now(),
                receptorId
        );
        movimientoRepository.save(ingreso);
    }
}