package com.Gestor.gastos.Movimiento.infrastructure;

import com.Gestor.gastos.Movimiento.application.*;
import com.Gestor.gastos.Movimiento.domain.Categoria;
import com.Gestor.gastos.Movimiento.domain.Movimiento;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/movimientos")
public class MovimientoController {

    private final ObtenerMovimientosUseCase obtenerMovimientosUseCase;
    private final CrearMovimientoUseCase crearMovimientoUseCase;
    private final ModificarMovimientoUseCase modificarMovimientoUseCase;
    private final EliminarMovimientoUseCase eliminarMovimientoUseCase;
    private final TransferenciaUseCase transferenciaUseCase;

    public MovimientoController(ObtenerMovimientosUseCase obtenerMovimientosUseCase,
                                CrearMovimientoUseCase crearMovimientoUseCase,
                                ModificarMovimientoUseCase modificarMovimientoUseCase,
                                EliminarMovimientoUseCase eliminarMovimientoUseCase,
                                TransferenciaUseCase transferenciaUseCase) {
        this.obtenerMovimientosUseCase = obtenerMovimientosUseCase;
        this.crearMovimientoUseCase = crearMovimientoUseCase;
        this.modificarMovimientoUseCase = modificarMovimientoUseCase;
        this.eliminarMovimientoUseCase = eliminarMovimientoUseCase;
        this.transferenciaUseCase = transferenciaUseCase;
    }

    @GetMapping("/usuario/{usuarioId}")
    public List<Movimiento> obtenerPorUsuario(@PathVariable Long usuarioId) {
        return obtenerMovimientosUseCase.ejecutar(usuarioId);
    }

    @PostMapping
    public void crear(@RequestParam String descripcion,
                      @RequestParam Double importe,
                      @RequestParam Categoria categoria,
                      @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate fecha,
                      @RequestParam Long usuarioId,
                      @RequestParam Long adminId) {
        crearMovimientoUseCase.ejecutar(descripcion, importe, categoria, fecha, usuarioId, adminId);
    }

    @PutMapping("/{id}")
    public void actualizar(@PathVariable Long id,
                           @RequestParam String descripcion,
                           @RequestParam Double importe,
                           @RequestParam Categoria categoria,
                           @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate fecha,
                           @RequestParam Long usuarioId,
                           @RequestParam Long adminId) {
        modificarMovimientoUseCase.ejecutar(id, descripcion, importe, categoria, fecha, usuarioId, adminId);
    }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Long id, @RequestParam Long adminId) {
        eliminarMovimientoUseCase.ejecutar(id, adminId);
    }


    @PostMapping("/transferencia")
    public ResponseEntity<String> realizarTransferencia(@RequestParam Long emisorId,
                                                        @RequestParam Long receptorId,
                                                        @RequestParam Double importe,
                                                        @RequestParam String concepto) {
        try {
            transferenciaUseCase.ejecutar(emisorId, receptorId, importe, concepto);
            return ResponseEntity.ok("Transferencia completada");
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("Error en la transferencia: " + e.getMessage());
        }
    }
}