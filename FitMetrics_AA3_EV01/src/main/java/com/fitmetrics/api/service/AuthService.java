package com.fitmetrics.api.service;

import com.fitmetrics.api.dto.AuthResponseDTO;
import com.fitmetrics.api.dto.LoginRequestDTO;
import com.fitmetrics.api.dto.RegistroRequestDTO;
import com.fitmetrics.api.exception.AuthenticationFailedException;
import com.fitmetrics.api.exception.DuplicateEmailException;
import com.fitmetrics.api.model.Usuario;
import com.fitmetrics.api.repository.UsuarioRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.time.LocalDateTime;
import java.util.HexFormat;
import java.util.UUID;

/**
 * Servicio de negocio encargado del registro de usuarios y la verificación de credenciales
 * para el inicio de sesión en FitMetrics (Evidencia GA7-220501096-AA5-EV01).
 */
@Service
public class AuthService {

    private static final Logger log = LoggerFactory.getLogger(AuthService.class);
    private static final int ROL_ATLETA_POR_DEFECTO = 1;

    private final UsuarioRepository usuarioRepository;

    public AuthService(UsuarioRepository usuarioRepository) {
        this.usuarioRepository = usuarioRepository;
    }

    /**
     * Registra un nuevo usuario validando que el correo electrónico no exista previamente
     * y almacenando su contraseña cifrada mediante SHA-256.
     *
     * @param request datos de registro enviados por el cliente
     * @return respuesta con los datos del usuario creado y token de sesión
     */
    @Transactional
    public AuthResponseDTO registrarUsuario(RegistroRequestDTO request) {
        String emailNormalizado = request.getEmail().trim().toLowerCase();
        log.debug("Registrando usuario con email={}", emailNormalizado);

        // Verificar unicidad del correo electrónico antes de persistir
        if (usuarioRepository.existsByEmail(emailNormalizado)) {
            throw new DuplicateEmailException("El correo ya se encuentra registrado: " + emailNormalizado);
        }

        Usuario nuevo = new Usuario();
        nuevo.setNombre(request.getNombre().trim());
        nuevo.setApellido(request.getApellido().trim());
        nuevo.setEmail(emailNormalizado);
        nuevo.setPasswordHash(generarHashSha256(request.getPassword()));
        nuevo.setEstado("ACTIVO");
        nuevo.setIdRolFk(ROL_ATLETA_POR_DEFECTO);
        nuevo.setCreadoEn(LocalDateTime.now());

        Usuario guardado = usuarioRepository.save(nuevo);
        String token = UUID.randomUUID().toString();

        return new AuthResponseDTO(
                true,
                "Registro exitoso",
                guardado.getIdUsuario(),
                guardado.getNombre() + " " + guardado.getApellido(),
                guardado.getEmail(),
                token
        );
    }

    /**
     * Autentica a un usuario validando existencia, estado activo y coincidencia de contraseña.
     *
     * @param request credenciales de acceso (correo y contraseña)
     * @return respuesta con mensaje de autenticación satisfactoria si las credenciales coinciden
     * @throws AuthenticationFailedException si el usuario no existe, está inactivo o la contraseña falla
     */
    @Transactional(readOnly = true)
    public AuthResponseDTO iniciarSesion(LoginRequestDTO request) {
        String emailNormalizado = request.getEmail().trim().toLowerCase();
        log.debug("Validando inicio de sesion para email={}", emailNormalizado);

        Usuario usuario = usuarioRepository.findByEmail(emailNormalizado)
                .orElseThrow(() -> new AuthenticationFailedException(
                        "Error en la autenticación: credenciales inválidas"));

        // Impedir acceso a cuentas inactivas o suspendidas
        if (!"ACTIVO".equalsIgnoreCase(usuario.getEstado())) {
            throw new AuthenticationFailedException("Error en la autenticación: usuario inactivo");
        }

        // Comparar el hash SHA-256 de la contraseña ingresada contra el almacenado en BD
        String hashIngresado = generarHashSha256(request.getPassword());
        if (!hashIngresado.equals(usuario.getPasswordHash())) {
            throw new AuthenticationFailedException("Error en la autenticación: credenciales inválidas");
        }

        String token = UUID.randomUUID().toString();
        return new AuthResponseDTO(
                true,
                "Autenticación satisfactoria",
                usuario.getIdUsuario(),
                usuario.getNombre() + " " + usuario.getApellido(),
                usuario.getEmail(),
                token
        );
    }

    /**
     * Genera el resumen criptográfico SHA-256 en formato hexadecimal para una contraseña en texto plano.
     *
     * @param textoPlano contraseña sin cifrar
     * @return cadena hexadecimal de 64 caracteres
     */
    private String generarHashSha256(String textoPlano) {
        try {
            MessageDigest digest = MessageDigest.getInstance("SHA-256");
            byte[] encoded = digest.digest(textoPlano.getBytes(StandardCharsets.UTF_8));
            return HexFormat.of().formatHex(encoded);
        } catch (NoSuchAlgorithmException e) {
            throw new IllegalStateException("Algoritmo SHA-256 no disponible", e);
        }
    }
}
