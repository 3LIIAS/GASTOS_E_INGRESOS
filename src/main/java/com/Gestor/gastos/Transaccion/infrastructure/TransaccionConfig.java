package com.Gestor.gastos.Transaccion.infrastructure;

import com.Gestor.gastos.Transaccion.application.CrearTransaccionUseCase;
import com.Gestor.gastos.Transaccion.application.EliminarTransaccionUseCase;
import com.Gestor.gastos.Transaccion.application.ModificarTransaccionUseCase;
import com.Gestor.gastos.Transaccion.application.ObtenerTransaccionesUseCase;
import com.Gestor.gastos.Transaccion.domain.TransaccionRepository;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class TransaccionConfig {

    @Bean
    public CrearTransaccionUseCase crearTransaccionUseCase(
            TransaccionRepository repository,
            SpringDataNotificacionRepository notificacionRepo) {
        return new CrearTransaccionUseCase(repository, notificacionRepo);
    }

    @Bean
    public ObtenerTransaccionesUseCase obtenerTransaccionsUseCase(TransaccionRepository repository) {
        return new ObtenerTransaccionesUseCase(repository);
    }

    @Bean
    public ModificarTransaccionUseCase modificarTransaccionUseCase(
            TransaccionRepository repository,
            SpringDataNotificacionRepository notificacionRepo) {
        return new ModificarTransaccionUseCase(repository, notificacionRepo);
    }

    @Bean
    public EliminarTransaccionUseCase eliminarTransaccionUseCase(
            TransaccionRepository repository,
            SpringDataNotificacionRepository notificacionRepo) {
        return new EliminarTransaccionUseCase(repository, notificacionRepo);
    }
}