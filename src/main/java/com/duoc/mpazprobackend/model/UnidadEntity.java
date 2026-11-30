package com.duoc.mpazprobackend.model;

import jakarta.persistence.*;

@Entity
@Table(name = "unidades")
public class UnidadEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idUnidad;

    private Long idAsignatura;
    private String asignaturaNombre;
    private String titulo;

    @Column(length = 1000)
    private String descripcion;

    @Column(length = 4000)
    private String contenido;

    @Column(columnDefinition = "TEXT")
    private String preguntasJson = "";

    private String estado = "En revisión"; // En revisión, Autorizado, Publicado, Deshabilitado
    private String observacionUtp = "";

    public Long getIdUnidad() { return idUnidad; }
    public void setIdUnidad(Long idUnidad) { this.idUnidad = idUnidad; }

    public Long getIdAsignatura() { return idAsignatura; }
    public void setIdAsignatura(Long idAsignatura) { this.idAsignatura = idAsignatura; }

    public String getAsignaturaNombre() { return asignaturaNombre; }
    public void setAsignaturaNombre(String asignaturaNombre) { this.asignaturaNombre = asignaturaNombre; }

    public String getTitulo() { return titulo; }
    public void setTitulo(String titulo) { this.titulo = titulo; }

    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }

    public String getContenido() { return contenido; }
    public void setContenido(String contenido) { this.contenido = contenido; }

    public String getPreguntasJson() { return preguntasJson; }
    public void setPreguntasJson(String preguntasJson) { this.preguntasJson = preguntasJson; }

    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }

    public String getObservacionUtp() { return observacionUtp; }
    public void setObservacionUtp(String observacionUtp) { this.observacionUtp = observacionUtp; }
}