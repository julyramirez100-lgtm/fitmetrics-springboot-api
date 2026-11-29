package com.fitmetrics.api.service;

import com.fitmetrics.api.dto.MedicionRequestDTO;
import com.fitmetrics.api.dto.MedicionResponseDTO;
import com.fitmetrics.api.exception.ResourceNotFoundException;
import com.fitmetrics.api.model.MedicionHistoria;
import com.fitmetrics.api.model.Usuario;
import com.fitmetrics.api.repository.MedicionRepository;
import com.fitmetrics.api.repository.UsuarioRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class MetricsService {

    private static final Logger log = LoggerFactory.getLogger(MetricsService.class);

    private final MedicionRepository medicionRepository;
    private final UsuarioRepository usuarioRepository;

    public MetricsService(MedicionRepository medicionRepository, UsuarioRepository usuarioRepository) {
        this.medicionRepository = medicionRepository;
        this.usuarioRepository = usuarioRepository;
    }

    @Transactional
    public MedicionResponseDTO registrarMedicion(MedicionRequestDTO request) {
        log.debug("Creando medicion para idUsuario={}", request.getIdUsuario());

        Usuario usuario = usuarioRepository.findById(request.getIdUsuario())
                .orElseThrow(() -> new ResourceNotFoundException("Usuario no encontrado: " + request.getIdUsuario()));

        MedicionHistoria medicion = new MedicionHistoria();
        medicion.setUsuario(usuario);
        medicion.setFechaMedicion(LocalDateTime.now());
        copyFields(request, medicion);

        MedicionHistoria saved = medicionRepository.save(medicion);
        return toResponseDTO(saved);
    }

    @Transactional(readOnly = true)
    public List<MedicionResponseDTO> obtenerHistorialPorUsuario(Integer idUsuario) {
        if (!usuarioRepository.existsById(idUsuario)) {
            throw new ResourceNotFoundException("Usuario no encontrado: " + idUsuario);
        }
        return medicionRepository.findByUsuarioIdUsuarioOrderByFechaMedicionDesc(idUsuario)
                .stream()
                .map(this::toResponseDTO)
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public MedicionResponseDTO obtenerMedicionPorId(Integer idMedicion) {
        MedicionHistoria medicion = medicionRepository.findById(idMedicion)
                .orElseThrow(() -> new ResourceNotFoundException("Medicion no encontrada: " + idMedicion));
        return toResponseDTO(medicion);
    }

    @Transactional
    public MedicionResponseDTO actualizarMedicion(Integer idMedicion, MedicionRequestDTO request) {
        log.debug("Actualizando medicion id={}", idMedicion);
        MedicionHistoria existente = medicionRepository.findById(idMedicion)
                .orElseThrow(() -> new ResourceNotFoundException("Medicion no encontrada: " + idMedicion));

        copyFields(request, existente);
        return toResponseDTO(medicionRepository.save(existente));
    }

    @Transactional
    public void eliminarMedicion(Integer idMedicion) {
        if (!medicionRepository.existsById(idMedicion)) {
            throw new ResourceNotFoundException("Medicion no encontrada: " + idMedicion);
        }
        medicionRepository.deleteById(idMedicion);
    }

    private void copyFields(MedicionRequestDTO dto, MedicionHistoria target) {
        target.setPesoKg(dto.getPesoKg());
        target.setEstaturaMomentoCm(dto.getEstaturaMomentoCm());
        target.setPerimetroCuelloCm(dto.getPerimetroCuelloCm());
        target.setPerimetroCinturaCm(dto.getPerimetroCinturaCm());
        target.setPerimetroCaderaCm(dto.getPerimetroCaderaCm());
        target.setCaderaAltaCm(dto.getCaderaAltaCm());
        target.setPerimetroPechoCm(dto.getPerimetroPechoCm());
        target.setPerimetroBrazoCm(dto.getPerimetroBrazoCm());
        target.setPerimetroMusloCm(dto.getPerimetroMusloCm());
        target.setObservaciones(dto.getObservaciones());
    }

    private MedicionResponseDTO toResponseDTO(MedicionHistoria m) {
        MedicionResponseDTO res = new MedicionResponseDTO();
        res.setIdMedicion(m.getIdMedicion());
        res.setIdUsuario(m.getUsuario().getIdUsuario());
        res.setFechaMedicion(m.getFechaMedicion());
        res.setPesoKg(m.getPesoKg());
        res.setEstaturaMomentoCm(m.getEstaturaMomentoCm());
        res.setPerimetroCuelloCm(m.getPerimetroCuelloCm());
        res.setPerimetroCinturaCm(m.getPerimetroCinturaCm());
        res.setPerimetroCaderaCm(m.getPerimetroCaderaCm());
        res.setObservaciones(m.getObservaciones());

        // Calculo IMC = peso_kg / (estatura_m)^2 y relacion cintura-altura (ICA)
        if (m.getEstaturaMomentoCm() != null && m.getEstaturaMomentoCm().compareTo(BigDecimal.ZERO) > 0) {
            double estaturaM = m.getEstaturaMomentoCm().doubleValue() / 100.0;
            double imcRaw = m.getPesoKg().doubleValue() / (estaturaM * estaturaM);
            double imc = BigDecimal.valueOf(imcRaw).setScale(2, RoundingMode.HALF_UP).doubleValue();
            res.setImc(imc);
            res.setClasificacionImc(getClasificacionImc(imc));

            double icaRaw = m.getPerimetroCinturaCm().doubleValue() / m.getEstaturaMomentoCm().doubleValue();
            res.setIndiceCinturaAltura(BigDecimal.valueOf(icaRaw).setScale(2, RoundingMode.HALF_UP).doubleValue());
        }

        return res;
    }

    private String getClasificacionImc(double imc) {
        if (imc < 18.5) return "Bajo peso";
        if (imc < 25.0) return "Peso saludable";
        if (imc < 30.0) return "Sobrepeso";
        return "Obesidad";
    }
}
