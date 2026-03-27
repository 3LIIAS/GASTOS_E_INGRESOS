package com.Gestor.gastos.Transaccion.infrastructure;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/notificaciones")
public class NotificacionController {

    private final SpringDataNotificacionRepository repository;

    public NotificacionController(SpringDataNotificacionRepository repository) {
        this.repository = repository;
    }

    @GetMapping("/usuario/{usuarioId}")
    public List<NotificacionEntity> obtener(@PathVariable Long usuarioId) {
        return repository.findByUsuarioIdAndLeidaFalse(usuarioId);
    }

    @PostMapping("/usuario/{usuarioId}/leer")
    public void marcarComoLeidas(@PathVariable Long usuarioId) {
        List<NotificacionEntity> lista = repository.findByUsuarioIdAndLeidaFalse(usuarioId);
        lista.forEach(n -> n.setLeida(true));
        repository.saveAll(lista);
    }
}