package com.fitmetrics.api.controller;

import com.fitmetrics.api.dto.MedicionRequestDTO;
import com.fitmetrics.api.dto.MedicionResponseDTO;
import com.fitmetrics.api.service.MetricsService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/mediciones")
@CrossOrigin(origins = "*")
public class MedicionController {

    private final MetricsService metricsService;

    public MedicionController(MetricsService metricsService) {
        this.metricsService = metricsService;
    }

    @PostMapping
    public ResponseEntity<MedicionResponseDTO> crearMedicion(@Valid @RequestBody MedicionRequestDTO request) {
        MedicionResponseDTO creada = metricsService.registrarMedicion(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(creada);
    }

    @GetMapping("/{id}")
    public ResponseEntity<MedicionResponseDTO> obtenerPorId(@PathVariable("id") Integer idMedicion) {
        return ResponseEntity.ok(metricsService.obtenerMedicionPorId(idMedicion));
    }

    @GetMapping("/usuario/{idUsuario}")
    public ResponseEntity<List<MedicionResponseDTO>> listarPorUsuario(@PathVariable("idUsuario") Integer idUsuario) {
        return ResponseEntity.ok(metricsService.obtenerHistorialPorUsuario(idUsuario));
    }

    @PutMapping("/{id}")
    public ResponseEntity<MedicionResponseDTO> actualizarMedicion(
            @PathVariable("id") Integer idMedicion,
            @Valid @RequestBody MedicionRequestDTO request) {
        return ResponseEntity.ok(metricsService.actualizarMedicion(idMedicion, request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarMedicion(@PathVariable("id") Integer idMedicion) {
        metricsService.eliminarMedicion(idMedicion);
        return ResponseEntity.noContent().build();
    }
}
