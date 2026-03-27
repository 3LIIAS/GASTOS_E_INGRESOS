package com.Gestor.gastos.Transaccion.infrastructure;

import com.Gestor.gastos.Transaccion.application.*;
import com.Gestor.gastos.Transaccion.domain.Categoria;
import com.Gestor.gastos.Transaccion.domain.Transaccion;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/transacciones")
@CrossOrigin(origins = "*") // Permite que el JS del navegador se comunique con el servidor
public class TransaccionController {

    private final ObtenerTransaccionesUseCase obtenerTransaccionesUseCase;
    private final CrearTransaccionUseCase crearTransaccionUseCase;
    private final ModificarTransaccionUseCase modificarTransaccionUseCase;
    private final EliminarTransaccionUseCase eliminarTransaccionUseCase;
    private final TransferenciaUseCase transferenciaUseCase;

    public TransaccionController(ObtenerTransaccionesUseCase obtenerTransaccionesUseCase,
                                 CrearTransaccionUseCase crearTransaccionUseCase,
                                 ModificarTransaccionUseCase modificarTransaccionUseCase,
                                 EliminarTransaccionUseCase eliminarTransaccionUseCase,
                                 TransferenciaUseCase transferenciaUseCase) {
        this.obtenerTransaccionesUseCase = obtenerTransaccionesUseCase;
        this.crearTransaccionUseCase = crearTransaccionUseCase;
        this.modificarTransaccionUseCase = modificarTransaccionUseCase;
        this.eliminarTransaccionUseCase = eliminarTransaccionUseCase;
        this.transferenciaUseCase = transferenciaUseCase;
    }

    @GetMapping("/usuario/{usuarioId}")
    public List<Transaccion> obtenerPorUsuario(@PathVariable Long usuarioId) {
        return obtenerTransaccionesUseCase.ejecutar(usuarioId);
    }

    @PostMapping
    public void crear(@RequestParam String descripcion,
                      @RequestParam Double importe,
                      @RequestParam Categoria categoria,
                      @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate fecha,
                      @RequestParam Long usuarioId,
                      @RequestParam(required = false) Long adminId) { // Ahora es opcional

        // Si no se envía adminId, usamos el propio usuarioId para que la app no explote
        Long autorId = (adminId != null) ? adminId : usuarioId;
        crearTransaccionUseCase.ejecutar(descripcion, importe, categoria, fecha, usuarioId, autorId);
    }

    @PutMapping("/{id}")
    public void actualizar(@PathVariable Long id,
                           @RequestParam String descripcion,
                           @RequestParam Double importe,
                           @RequestParam Categoria categoria,
                           @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate fecha,
                           @RequestParam Long usuarioId,
                           @RequestParam(required = false) Long adminId) { // Ahora es opcional

        Long autorId = (adminId != null) ? adminId : usuarioId;
        modificarTransaccionUseCase.ejecutar(id, descripcion, importe, categoria, fecha, usuarioId, autorId);
    }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Long id, @RequestParam(required = false) Long adminId) {
        // Si adminId es null, intentamos borrarlo como usuario normal (puedes ajustar esta lógica)
        eliminarTransaccionUseCase.ejecutar(id, adminId);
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