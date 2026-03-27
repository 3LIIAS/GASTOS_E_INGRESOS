package com.Gestor.gastos.Movimiento.infrastructure;

import com.Gestor.gastos.Movimiento.application.CrearMovimientoUseCase;
import com.Gestor.gastos.Movimiento.application.EliminarMovimientoUseCase;
import com.Gestor.gastos.Movimiento.application.ModificarMovimientoUseCase;
import com.Gestor.gastos.Movimiento.application.ObtenerMovimientosUseCase;
import com.Gestor.gastos.Movimiento.domain.MovimientoRepository;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class MovimientoConfig {

    @Bean
    public CrearMovimientoUseCase crearMovimientoUseCase(
            MovimientoRepository repository,
            SpringDataNotificacionRepository notificacionRepo) {
        return new CrearMovimientoUseCase(repository, notificacionRepo);
    }

    @Bean
    public ObtenerMovimientosUseCase obtenerMovimientosUseCase(MovimientoRepository repository) {
        return new ObtenerMovimientosUseCase(repository);
    }

    @Bean
    public ModificarMovimientoUseCase modificarMovimientoUseCase(
            MovimientoRepository repository,
            SpringDataNotificacionRepository notificacionRepo) {
        return new ModificarMovimientoUseCase(repository, notificacionRepo);
    }

    @Bean
    public EliminarMovimientoUseCase eliminarMovimientoUseCase(
            MovimientoRepository repository,
            SpringDataNotificacionRepository notificacionRepo) {
        return new EliminarMovimientoUseCase(repository, notificacionRepo);
    }
}