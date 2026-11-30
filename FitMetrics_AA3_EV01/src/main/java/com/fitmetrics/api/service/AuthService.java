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

// Servicio con la logica de registro y autenticacion de usuarios
@Service
public class AuthService {

    private static final Logger log = LoggerFactory.getLogger(AuthService.class);
    private static final int ROL_ATLETA = 1;

    private final UsuarioRepository usuarioRepository;

    public AuthService(UsuarioRepository usuarioRepository) {
        this.usuarioRepository = usuarioRepository;
    }

    // Registra un usuario nuevo validando que el correo no exista previamente
    @Transactional
    public AuthResponseDTO registrarUsuario(RegistroRequestDTO request) {
        String emailNormalizado = request.getEmail().trim().toLowerCase();
        log.debug("Registrando usuario con email={}", emailNormalizado);

        if (usuarioRepository.existsByEmail(emailNormalizado)) {
            throw new DuplicateEmailException("El correo ya se encuentra registrado: " + emailNormalizado);
        }

        Usuario nuevo = new Usuario();
        nuevo.setNombre(request.getNombre().trim());
        nuevo.setApellido(request.getApellido().trim());
        nuevo.setEmail(emailNormalizado);
        // Se guarda la contraseña cifrada en SHA-256
        nuevo.setPasswordHash(generarHashSha256(request.getPassword()));
        nuevo.setEstado("ACTIVO");
        nuevo.setIdRolFk(ROL_ATLETA);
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

    // Verifica correo, estado activo y contraseña para permitir el ingreso
    @Transactional(readOnly = true)
    public AuthResponseDTO iniciarSesion(LoginRequestDTO request) {
        String emailNormalizado = request.getEmail().trim().toLowerCase();
        log.debug("Validando inicio de sesion para email={}", emailNormalizado);

        Usuario usuario = usuarioRepository.findByEmail(emailNormalizado)
                .orElseThrow(() -> new AuthenticationFailedException(
                        "Error en la autenticación: credenciales inválidas"));

        if (!"ACTIVO".equalsIgnoreCase(usuario.getEstado())) {
            throw new AuthenticationFailedException("Error en la autenticación: usuario inactivo");
        }

        // Compara el hash ingresado contra el almacenado en la base de datos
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

    // Genera el hash SHA-256 en formato hexadecimal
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
