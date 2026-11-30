package com.fitmetrics.api.controller;

import com.fitmetrics.api.dto.AuthResponseDTO;
import com.fitmetrics.api.dto.LoginRequestDTO;
import com.fitmetrics.api.dto.RegistroRequestDTO;
import com.fitmetrics.api.service.AuthService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

/**
 * Controlador REST encargado de los servicios web de registro e inicio de sesión.
 * Evidencia GA7-220501096-AA5-EV01: Diseño y desarrollo de servicios web - caso.
 */
@RestController
@RequestMapping("/api/v1/auth")
@CrossOrigin(origins = "*")
public class AuthController {

    private final AuthService authService;

    /**
     * Inyección de dependencias del servicio de autenticación.
     *
     * @param authService servicio con la lógica de registro y validación de credenciales
     */
    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    /**
     * Registra un nuevo usuario en el sistema FitMetrics.
     *
     * @param request datos del usuario (nombre, apellido, correo y contraseña)
     * @return HTTP 201 Created con la confirmación del registro y token de sesión
     */
    @PostMapping("/registro")
    public ResponseEntity<AuthResponseDTO> registrar(@Valid @RequestBody RegistroRequestDTO request) {
        AuthResponseDTO respuesta = authService.registrarUsuario(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(respuesta);
    }

    /**
     * Valida las credenciales de acceso (usuario/correo y contraseña).
     * Si son válidas responde HTTP 200 con mensaje de autenticación satisfactoria;
     * en caso contrario, el manejador global responde HTTP 401 con error en la autenticación.
     *
     * @param request credenciales ingresadas por el usuario
     * @return HTTP 200 OK con el resultado de la autenticación
     */
    @PostMapping("/login")
    public ResponseEntity<AuthResponseDTO> login(@Valid @RequestBody LoginRequestDTO request) {
        AuthResponseDTO respuesta = authService.iniciarSesion(request);
        return ResponseEntity.ok(respuesta);
    }
}
