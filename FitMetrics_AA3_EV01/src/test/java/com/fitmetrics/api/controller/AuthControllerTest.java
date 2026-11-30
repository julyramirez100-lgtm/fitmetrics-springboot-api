package com.fitmetrics.api.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fitmetrics.api.dto.AuthResponseDTO;
import com.fitmetrics.api.dto.LoginRequestDTO;
import com.fitmetrics.api.dto.RegistroRequestDTO;
import com.fitmetrics.api.exception.AuthenticationFailedException;
import com.fitmetrics.api.exception.DuplicateEmailException;
import com.fitmetrics.api.exception.GlobalExceptionHandler;
import com.fitmetrics.api.service.AuthService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.context.annotation.Import;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

/**
 * Pruebas de capa web (MockMvc) para los endpoints de registro e inicio de sesión en {@link AuthController}.
 */
@WebMvcTest(AuthController.class)
@Import(GlobalExceptionHandler.class)
class AuthControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @MockBean
    private AuthService authService;

    @Test
    void registro_datosValidos_retorna201Created() throws Exception {
        RegistroRequestDTO req = new RegistroRequestDTO();
        req.setNombre("July");
        req.setApellido("Ramírez");
        req.setEmail("july@fitmetrics.com");
        req.setPassword("123456");

        AuthResponseDTO res = new AuthResponseDTO(
                true, "Registro exitoso", 1, "July Ramírez", "july@fitmetrics.com", "token-123");
        when(authService.registrarUsuario(any(RegistroRequestDTO.class))).thenReturn(res);

        mockMvc.perform(post("/api/v1/auth/registro")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(req)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.autenticado").value(true))
                .andExpect(jsonPath("$.mensaje").value("Registro exitoso"))
                .andExpect(jsonPath("$.email").value("july@fitmetrics.com"));
    }

    @Test
    void registro_correoDuplicado_retorna409Conflict() throws Exception {
        RegistroRequestDTO req = new RegistroRequestDTO();
        req.setNombre("July");
        req.setApellido("Ramírez");
        req.setEmail("july@fitmetrics.com");
        req.setPassword("123456");

        when(authService.registrarUsuario(any(RegistroRequestDTO.class)))
                .thenThrow(new DuplicateEmailException("El correo ya se encuentra registrado: july@fitmetrics.com"));

        mockMvc.perform(post("/api/v1/auth/registro")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(req)))
                .andExpect(status().isConflict())
                .andExpect(jsonPath("$.autenticado").value(false))
                .andExpect(jsonPath("$.status").value(409));
    }

    @Test
    void login_credencialesCorrectas_retorna200AutenticacionSatisfactoria() throws Exception {
        LoginRequestDTO req = new LoginRequestDTO();
        req.setEmail("july@fitmetrics.com");
        req.setPassword("123456");

        AuthResponseDTO res = new AuthResponseDTO(
                true, "Autenticación satisfactoria", 1, "July Ramírez", "july@fitmetrics.com", "token-abc");
        when(authService.iniciarSesion(any(LoginRequestDTO.class))).thenReturn(res);

        mockMvc.perform(post("/api/v1/auth/login")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(req)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.autenticado").value(true))
                .andExpect(jsonPath("$.mensaje").value("Autenticación satisfactoria"));
    }

    @Test
    void login_credencialesInvalidas_retorna401ErrorAutenticacion() throws Exception {
        LoginRequestDTO req = new LoginRequestDTO();
        req.setEmail("july@fitmetrics.com");
        req.setPassword("incorrecta");

        when(authService.iniciarSesion(any(LoginRequestDTO.class)))
                .thenThrow(new AuthenticationFailedException("Error en la autenticación: credenciales inválidas"));

        mockMvc.perform(post("/api/v1/auth/login")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(req)))
                .andExpect(status().isUnauthorized())
                .andExpect(jsonPath("$.autenticado").value(false))
                .andExpect(jsonPath("$.status").value(401))
                .andExpect(jsonPath("$.message").value("Error en la autenticación: credenciales inválidas"));
    }

    @Test
    void login_camposVacios_retorna400BadRequest() throws Exception {
        LoginRequestDTO req = new LoginRequestDTO();
        req.setEmail("");
        req.setPassword("");

        mockMvc.perform(post("/api/v1/auth/login")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(req)))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.error").value("Validation Error"))
                .andExpect(jsonPath("$.fields.email").exists())
                .andExpect(jsonPath("$.fields.password").exists());
    }
}
