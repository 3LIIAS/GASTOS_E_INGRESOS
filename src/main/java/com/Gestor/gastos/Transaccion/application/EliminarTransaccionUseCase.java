package com.Gestor.gastos.Transaccion.application;

import com.Gestor.gastos.Transaccion.domain.TransaccionRepository;
import com.Gestor.gastos.Transaccion.infrastructure.NotificacionEntity;
import com.Gestor.gastos.Transaccion.infrastructure.SpringDataNotificacionRepository;
import org.springframework.stereotype.Service;

@Service
public class EliminarTransaccionUseCase {
    private final TransaccionRepository repository;
    private final SpringDataNotificacionRepository notificacionRepo;

    public EliminarTransaccionUseCase(TransaccionRepository repository, SpringDataNotificacionRepository notificacionRepo) {
        this.repository = repository;
        this.notificacionRepo = notificacionRepo;
    }

    public void ejecutar(Long id, Long adminId) {
        repository.findById(id).ifPresent(Transaccion -> {
            Long usuarioId = Transaccion.getUsuarioId();
            repository.deleteById(id);

            if (adminId != null && !adminId.equals(usuarioId)) {
                notificacionRepo.save(new NotificacionEntity(usuarioId,
                        "El administrador ha eliminado un Transaccion de tu cuenta."));
            }
        });
    }
}