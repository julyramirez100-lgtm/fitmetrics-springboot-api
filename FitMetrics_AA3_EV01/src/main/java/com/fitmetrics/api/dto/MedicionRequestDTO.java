package com.fitmetrics.api.dto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotNull;
import java.math.BigDecimal;

public class MedicionRequestDTO {

    @NotNull(message = "El idUsuario es obligatorio")
    private Integer idUsuario;

    @NotNull(message = "El peso es obligatorio")
    @DecimalMin(value = "20.0", message = "El peso debe ser mayor a 20 kg")
    private BigDecimal pesoKg;

    @NotNull(message = "La estatura es obligatoria")
    @DecimalMin(value = "50.0", message = "La estatura debe ser mayor a 50 cm")
    private BigDecimal estaturaMomentoCm;

    @NotNull(message = "El perimetro de cuello es obligatorio")
    @DecimalMin(value = "10.0", message = "Valor de cuello fuera de rango")
    private BigDecimal perimetroCuelloCm;

    @NotNull(message = "El perimetro de cintura es obligatorio")
    @DecimalMin(value = "30.0", message = "Valor de cintura fuera de rango")
    private BigDecimal perimetroCinturaCm;

    private BigDecimal perimetroCaderaCm;
    private BigDecimal caderaAltaCm;
    private BigDecimal perimetroPechoCm;
    private BigDecimal perimetroBrazoCm;
    private BigDecimal perimetroMusloCm;
    private String observaciones;

    public Integer getIdUsuario() {
        return idUsuario;
    }

    public void setIdUsuario(Integer idUsuario) {
        this.idUsuario = idUsuario;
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

    public BigDecimal getCaderaAltaCm() {
        return caderaAltaCm;
    }

    public void setCaderaAltaCm(BigDecimal caderaAltaCm) {
        this.caderaAltaCm = caderaAltaCm;
    }

    public BigDecimal getPerimetroPechoCm() {
        return perimetroPechoCm;
    }

    public void setPerimetroPechoCm(BigDecimal perimetroPechoCm) {
        this.perimetroPechoCm = perimetroPechoCm;
    }

    public BigDecimal getPerimetroBrazoCm() {
        return perimetroBrazoCm;
    }

    public void setPerimetroBrazoCm(BigDecimal perimetroBrazoCm) {
        this.perimetroBrazoCm = perimetroBrazoCm;
    }

    public BigDecimal getPerimetroMusloCm() {
        return perimetroMusloCm;
    }

    public void setPerimetroMusloCm(BigDecimal perimetroMusloCm) {
        this.perimetroMusloCm = perimetroMusloCm;
    }

    public String getObservaciones() {
        return observaciones;
    }

    public void setObservaciones(String observaciones) {
        this.observaciones = observaciones;
    }
}
