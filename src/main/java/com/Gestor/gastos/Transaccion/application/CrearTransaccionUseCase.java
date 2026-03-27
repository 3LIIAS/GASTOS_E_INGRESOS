package com.Gestor.gastos.Transaccion.application;

import com.Gestor.gastos.Transaccion.domain.*;
import com.Gestor.gastos.Transaccion.infrastructure.NotificacionEntity;
import com.Gestor.gastos.Transaccion.infrastructure.SpringDataNotificacionRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;

@Service
public class CrearTransaccionUseCase {
    private final TransaccionRepository repository;
    private final SpringDataNotificacionRepository notificacionRepo;

    public CrearTransaccionUseCase(TransaccionRepository repository, SpringDataNotificacionRepository notificacionRepo) {
        this.repository = repository;
        this.notificacionRepo = notificacionRepo;
    }

    public void ejecutar(String descripcion, Double importe, Categoria categoria, LocalDate fecha, Long usuarioId, Long adminId) {
        Transaccion Transaccion = new Transaccion(null, descripcion, importe, categoria, fecha, usuarioId);
        repository.save(Transaccion);

        if (adminId != null && !adminId.equals(usuarioId)) {
            notificacionRepo.save(new NotificacionEntity(usuarioId,
                    "El administrador ha añadido un nuevo registro a tu cuenta: " + descripcion));
        }
    }
}