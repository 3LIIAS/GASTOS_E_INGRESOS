package com.Gestor.gastos.Auth.infrastructure;

import com.Gestor.gastos.Auth.application.LoginUseCase;
import com.Gestor.gastos.Auth.application.RegistroUseCase;
import com.Gestor.gastos.Auth.domain.Role;
import com.Gestor.gastos.Auth.domain.Usuario;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final RegistroUseCase registroUseCase;
    private final LoginUseCase loginUseCase;

    public AuthController(RegistroUseCase registroUseCase, LoginUseCase loginUseCase) {
        this.registroUseCase = registroUseCase;
        this.loginUseCase = loginUseCase;
    }

    @PostMapping("/registro")
    public ResponseEntity<String> registro(@RequestParam String email, @RequestParam String password, @RequestParam Role role) {
        try {
            registroUseCase.ejecutar(email, password, role);
            return ResponseEntity.ok("Usuario registrado con éxito");
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("Error: " + e.getMessage());
        }
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestParam String email, @RequestParam String password) {
        Optional<Usuario> oUsuario = loginUseCase.ejecutar(email, password);

        if (oUsuario.isPresent()) {
            Usuario u = oUsuario.get();
            Map<String, Object> respuesta = new HashMap<>();
            respuesta.put("id", u.getId());
            respuesta.put("email", u.getEmail());
            respuesta.put("rol", u.getRole().name());
            return ResponseEntity.ok(respuesta);
        } else {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Credenciales incorrectas");
        }
    }


    @GetMapping("/usuarios")
    public ResponseEntity<List<Usuario>> listarUsuarios() {
        return ResponseEntity.ok(registroUseCase.obtenerTodos());
    }
}