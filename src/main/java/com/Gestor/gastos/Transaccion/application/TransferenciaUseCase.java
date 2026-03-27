package com.Gestor.gastos.Transaccion.application;

import com.Gestor.gastos.Auth.infrastructure.SpringDataUsuarioRepository;
import com.Gestor.gastos.Transaccion.domain.Categoria;
import com.Gestor.gastos.Transaccion.domain.Transaccion;
import com.Gestor.gastos.Transaccion.domain.TransaccionRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;

@Service
public class TransferenciaUseCase {

    private final TransaccionRepository TransaccionRepository;
    private final SpringDataUsuarioRepository usuarioRepository;

    public TransferenciaUseCase(TransaccionRepository TransaccionRepository, SpringDataUsuarioRepository usuarioRepository) {
        this.TransaccionRepository = TransaccionRepository;
        this.usuarioRepository = usuarioRepository;
    }

    @Transactional
    public void ejecutar(Long emisorId, Long receptorId, Double importe, String nombreEmisor) {


        String nombreReceptor = usuarioRepository.findById(receptorId)
                .map(usuario -> usuario.getEmail())
                .orElse("Usuario desconocido");


        Transaccion gasto = new Transaccion(
                null,
                "Transferencia enviada a: " + nombreReceptor,
                importe,
                Categoria.GASTO,
                LocalDate.now(),
                emisorId
        );
        TransaccionRepository.save(gasto);


        Transaccion ingreso = new Transaccion(
                null,
                "Transferencia recibida de: " + nombreEmisor,
                importe,
                Categoria.INGRESO,
                LocalDate.now(),
                receptorId
        );
        TransaccionRepository.save(ingreso);
    }
}