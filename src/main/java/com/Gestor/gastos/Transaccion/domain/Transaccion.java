package com.Gestor.gastos.Transaccion.domain;

import java.time.LocalDate;

public class Transaccion {
    private Long id;
    private String descripcion;
    private Double importe;
    private Categoria categoria;
    private LocalDate fecha;
    private Long usuarioId;

    public Transaccion() {}

    public Transaccion(Long id, String descripcion, Double importe, Categoria categoria, LocalDate fecha, Long usuarioId) {
        this.id = id;
        this.descripcion = descripcion;
        this.importe = importe;
        this.categoria = categoria;
        this.fecha = fecha;
        this.usuarioId = usuarioId;
    }

    // Getters y Setters (Mantén los nombres originales para no romper el resto del código)
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }
    public Double getImporte() { return importe; }
    public void setImporte(Double importe) { this.importe = importe; }
    public Categoria getCategoria() { return categoria; }
    public void setCategoria(Categoria categoria) { this.categoria = categoria; }
    public LocalDate getFecha() { return fecha; }
    public void setFecha(LocalDate fecha) { this.fecha = fecha; }
    public Long getUsuarioId() { return usuarioId; }
    public void setUsuarioId(Long usuarioId) { this.usuarioId = usuarioId; }
}