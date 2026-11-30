package com.fitmetrics.api.service;

import com.fitmetrics.api.dto.AuthResponseDTO;
import com.fitmetrics.api.dto.LoginRequestDTO;
import com.fitmetrics.api.dto.RegistroRequestDTO;
import com.fitmetrics.api.exception.AuthenticationFailedException;
import com.fitmetrics.api.exception.DuplicateEmailException;
import com.fitmetrics.api.model.Usuario;
import com.fitmetrics.api.repository.UsuarioRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.util.HexFormat;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

/**
 * Pruebas unitarias para verificar el comportamiento de registro e inicio de sesión en {@link AuthService}.
 */
@ExtendWith(MockitoExtension.class)
class AuthServiceTest {

    @Mock
    private UsuarioRepository usuarioRepository;

    @InjectMocks
    private AuthService authService;

    private RegistroRequestDTO registroValido;

    @BeforeEach
    void setUp() {
        registroValido = new RegistroRequestDTO();
        registroValido.setNombre("July");
        registroValido.setApellido("Ramírez");
        registroValido.setEmail("July@FitMetrics.com");
        registroValido.setPassword("ClaveSegura123");
    }

    @Test
    void registrarUsuario_exito_guardaConHashYRolPorDefecto() {
        when(usuarioRepository.existsByEmail("july@fitmetrics.com")).thenReturn(false);
        when(usuarioRepository.save(any(Usuario.class))).thenAnswer(inv -> {
            Usuario u = inv.getArgument(0);
            u.setIdUsuario(10);
            return u;
        });

        AuthResponseDTO res = authService.registrarUsuario(registroValido);

        assertTrue(res.isAutenticado());
        assertEquals("Registro exitoso", res.getMensaje());
        assertEquals(10, res.getIdUsuario());
        assertEquals("July Ramírez", res.getNombreCompleto());
        assertEquals("july@fitmetrics.com", res.getEmail());
        assertNotNull(res.getTokenSesion());
        verify(usuarioRepository).save(argThat(u ->
                u.getIdRolFk() == 1
                        && "ACTIVO".equals(u.getEstado())
                        && !u.getPasswordHash().equals("ClaveSegura123")
                        && u.getPasswordHash().length() == 64
        ));
    }

    @Test
    void registrarUsuario_correoDuplicado_lanzaDuplicateEmailException() {
        when(usuarioRepository.existsByEmail("july@fitmetrics.com")).thenReturn(true);

        assertThrows(DuplicateEmailException.class, () -> authService.registrarUsuario(registroValido));
        verify(usuarioRepository, never()).save(any());
    }

    @Test
    void iniciarSesion_credencialesCorrectas_retornaAutenticacionSatisfactoria() throws Exception {
        Usuario usuario = crearUsuarioActivo("july@fitmetrics.com", "ClaveSegura123");
        when(usuarioRepository.findByEmail("july@fitmetrics.com")).thenReturn(Optional.of(usuario));

        LoginRequestDTO login = new LoginRequestDTO();
        login.setEmail("  JULY@fitmetrics.com ");
        login.setPassword("ClaveSegura123");

        AuthResponseDTO res = authService.iniciarSesion(login);

        assertTrue(res.isAutenticado());
        assertEquals("Autenticación satisfactoria", res.getMensaje());
        assertEquals(1, res.getIdUsuario());
        assertNotNull(res.getTokenSesion());
    }

    @Test
    void iniciarSesion_contrasenaIncorrecta_lanzaAuthenticationFailedException() throws Exception {
        Usuario usuario = crearUsuarioActivo("july@fitmetrics.com", "ClaveSegura123");
        when(usuarioRepository.findByEmail("july@fitmetrics.com")).thenReturn(Optional.of(usuario));

        LoginRequestDTO login = new LoginRequestDTO();
        login.setEmail("july@fitmetrics.com");
        login.setPassword("ClaveEquivocada");

        AuthenticationFailedException ex = assertThrows(
                AuthenticationFailedException.class,
                () -> authService.iniciarSesion(login)
        );
        assertTrue(ex.getMessage().contains("Error en la autenticación"));
    }

    @Test
    void iniciarSesion_usuarioNoExiste_lanzaAuthenticationFailedException() {
        when(usuarioRepository.findByEmail("noexiste@fitmetrics.com")).thenReturn(Optional.empty());

        LoginRequestDTO login = new LoginRequestDTO();
        login.setEmail("noexiste@fitmetrics.com");
        login.setPassword("Clave123");

        AuthenticationFailedException ex = assertThrows(
                AuthenticationFailedException.class,
                () -> authService.iniciarSesion(login)
        );
        assertTrue(ex.getMessage().contains("Error en la autenticación"));
    }

    @Test
    void iniciarSesion_usuarioInactivo_lanzaAuthenticationFailedException() throws Exception {
        Usuario usuario = crearUsuarioActivo("july@fitmetrics.com", "ClaveSegura123");
        usuario.setEstado("INACTIVO");
        when(usuarioRepository.findByEmail("july@fitmetrics.com")).thenReturn(Optional.of(usuario));

        LoginRequestDTO login = new LoginRequestDTO();
        login.setEmail("july@fitmetrics.com");
        login.setPassword("ClaveSegura123");

        AuthenticationFailedException ex = assertThrows(
                AuthenticationFailedException.class,
                () -> authService.iniciarSesion(login)
        );
        assertTrue(ex.getMessage().contains("usuario inactivo"));
    }

    private Usuario crearUsuarioActivo(String email, String passwordPlano) throws Exception {
        MessageDigest digest = MessageDigest.getInstance("SHA-256");
        String hash = HexFormat.of().formatHex(digest.digest(passwordPlano.getBytes(StandardCharsets.UTF_8)));

        Usuario u = new Usuario();
        u.setIdUsuario(1);
        u.setNombre("July");
        u.setApellido("Ramírez");
        u.setEmail(email);
        u.setPasswordHash(hash);
        u.setEstado("ACTIVO");
        u.setIdRolFk(1);
        return u;
    }
}
