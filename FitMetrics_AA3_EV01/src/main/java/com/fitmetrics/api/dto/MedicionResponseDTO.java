package com.fitmetrics.api.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class MedicionResponseDTO {

    private Integer idMedicion;
    private Integer idUsuario;
    private LocalDateTime fechaMedicion;
    private BigDecimal pesoKg;
    private BigDecimal estaturaMomentoCm;
    private BigDecimal perimetroCuelloCm;
    private BigDecimal perimetroCinturaCm;
    private BigDecimal perimetroCaderaCm;
    private Double imc;
    private String clasificacionImc;
    private Double indiceCinturaAltura;
    private String observaciones;

    public Integer getIdMedicion() {
        return idMedicion;
    }

    public void setIdMedicion(Integer idMedicion) {
        this.idMedicion = idMedicion;
    }

    public Integer getIdUsuario() {
        return idUsuario;
    }

    public void setIdUsuario(Integer idUsuario) {
        this.idUsuario = idUsuario;
    }

    public LocalDateTime getFechaMedicion() {
        return fechaMedicion;
    }

    public void setFechaMedicion(LocalDateTime fechaMedicion) {
        this.fechaMedicion = fechaMedicion;
    }

    public BigDecimal getPesoKg() {
        return pesoKg;
    }

    public void setPesoKg(BigDecimal pesoKg) {
        this.pesoKg = pesoKg;
    }

    public BigDecimal getEstaturaMomentoCm() {
        return estaturaMomentoCm;
    }

    public void setEstaturaMomentoCm(BigDecimal estaturaMomentoCm) {
        this.estaturaMomentoCm = estaturaMomentoCm;
    }

    public BigDecimal getPerimetroCuelloCm() {
        return perimetroCuelloCm;
    }

    public void setPerimetroCuelloCm(BigDecimal perimetroCuelloCm) {
        this.perimetroCuelloCm = perimetroCuelloCm;
    }

    public BigDecimal getPerimetroCinturaCm() {
        return perimetroCinturaCm;
    }

    public void setPerimetroCinturaCm(BigDecimal perimetroCinturaCm) {
        this.perimetroCinturaCm = perimetroCinturaCm;
    }

    public BigDecimal getPerimetroCaderaCm() {
        return perimetroCaderaCm;
    }

    public void setPerimetroCaderaCm(BigDecimal perimetroCaderaCm) {
        this.perimetroCaderaCm = perimetroCaderaCm;
    }

    public Double getImc() {
        return imc;
    }

    public void setImc(Double imc) {
        this.imc = imc;
    }

    public String getClasificacionImc() {
        return clasificacionImc;
    }

    public void setClasificacionImc(String clasificacionImc) {
        this.clasificacionImc = clasificacionImc;
    }

    public Double getIndiceCinturaAltura() {
        return indiceCinturaAltura;
    }

    public void setIndiceCinturaAltura(Double indiceCinturaAltura) {
        this.indiceCinturaAltura = indiceCinturaAltura;
    }

    public String getObservaciones() {
        return observaciones;
    }

    public void setObservaciones(String observaciones) {
        this.observaciones = observaciones;
    }
}
