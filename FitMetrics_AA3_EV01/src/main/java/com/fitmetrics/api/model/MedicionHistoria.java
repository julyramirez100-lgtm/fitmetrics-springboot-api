package com.fitmetrics.api.model;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "mediciones_historia")
public class MedicionHistoria {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_medicion")
    private Integer idMedicion;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_usuario_fk", nullable = false)
    private Usuario usuario;

    @Column(name = "fecha_medicion", nullable = false)
    private LocalDateTime fechaMedicion;

    @Column(name = "peso_kg", nullable = false, precision = 5, scale = 2)
    private BigDecimal pesoKg;

    @Column(name = "estatura_momento_cm", precision = 5, scale = 2)
    private BigDecimal estaturaMomentoCm;

    @Column(name = "perimetro_cuello_cm", nullable = false, precision = 4, scale = 1)
    private BigDecimal perimetroCuelloCm;

    @Column(name = "perimetro_cintura_cm", nullable = false, precision = 4, scale = 1)
    private BigDecimal perimetroCinturaCm;

    @Column(name = "perimetro_cadera_cm", precision = 4, scale = 1)
    private BigDecimal perimetroCaderaCm;

    @Column(name = "cadera_alta_cm", precision = 4, scale = 1)
    private BigDecimal caderaAltaCm;

    @Column(name = "perimetro_pecho_cm", precision = 4, scale = 1)
    private BigDecimal perimetroPechoCm;

    @Column(name = "perimetro_brazo_cm", precision = 4, scale = 1)
    private BigDecimal perimetroBrazoCm;

    @Column(name = "perimetro_muslo_cm", precision = 4, scale = 1)
    private BigDecimal perimetroMusloCm;

    @Column(name = "observaciones", columnDefinition = "TEXT")
    private String observaciones;

    public MedicionHistoria() {
        this.fechaMedicion = LocalDateTime.now();
    }

    public Integer getIdMedicion() {
        return idMedicion;
    }

    public void setIdMedicion(Integer idMedicion) {
        this.idMedicion = idMedicion;
    }

    public Usuario getUsuario() {
        return usuario;
    }

    public void setUsuario(Usuario usuario) {
        this.usuario = usuario;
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
