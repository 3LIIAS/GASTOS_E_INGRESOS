package com.Gestor.gastos.Movimiento.application;

import com.Gestor.gastos.Movimiento.domain.*;
import com.Gestor.gastos.Movimiento.infrastructure.NotificacionEntity;
import com.Gestor.gastos.Movimiento.infrastructure.SpringDataNotificacionRepository;
import org.springframework.stereotype.Service;
import java.time.LocalDate;

@Service
public class CrearMovimientoUseCase {
    private final MovimientoRepository repository;
    private final SpringDataNotificacionRepository notificacionRepo;

    public CrearMovimientoUseCase(MovimientoRepository repository, SpringDataNotificacionRepository notificacionRepo) {
        this.repository = repository;
        this.notificacionRepo = notificacionRepo;
    }

    public void ejecutar(String descripcion, Double importe, Categoria categoria, LocalDate fecha, Long usuarioId, Long adminId) {
        Movimiento movimiento = new Movimiento(null, descripcion, importe, categoria, fecha, usuarioId);
        repository.save(movimiento);

        if (adminId != null && !adminId.equals(usuarioId)) {
            notificacionRepo.save(new NotificacionEntity(usuarioId,
                    "El administrador ha añadido un nuevo registro a tu cuenta: " + descripcion));
        }
    }
}