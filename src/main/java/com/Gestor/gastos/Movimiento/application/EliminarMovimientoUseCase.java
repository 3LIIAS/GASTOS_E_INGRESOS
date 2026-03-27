package com.Gestor.gastos.Movimiento.application;

import com.Gestor.gastos.Movimiento.domain.Movimiento;
import com.Gestor.gastos.Movimiento.domain.MovimientoRepository;
import com.Gestor.gastos.Movimiento.infrastructure.NotificacionEntity;
import com.Gestor.gastos.Movimiento.infrastructure.SpringDataNotificacionRepository;
import org.springframework.stereotype.Service;

@Service
public class EliminarMovimientoUseCase {
    private final MovimientoRepository repository;
    private final SpringDataNotificacionRepository notificacionRepo;

    public EliminarMovimientoUseCase(MovimientoRepository repository, SpringDataNotificacionRepository notificacionRepo) {
        this.repository = repository;
        this.notificacionRepo = notificacionRepo;
    }

    public void ejecutar(Long id, Long adminId) {
        repository.findById(id).ifPresent(movimiento -> {
            Long usuarioId = movimiento.getUsuarioId();
            repository.deleteById(id);

            if (adminId != null && !adminId.equals(usuarioId)) {
                notificacionRepo.save(new NotificacionEntity(usuarioId,
                        "El administrador ha eliminado un movimiento de tu cuenta."));
            }
        });
    }
}