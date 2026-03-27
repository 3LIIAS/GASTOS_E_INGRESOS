package com.Gestor.gastos.Movimiento.domain;

import java.time.LocalDate;

public class Movimiento {
    private Long id;
    private String descripcion;
    private Double importe;
    private Categoria categoria;
    private LocalDate fecha;
    private Long usuarioId;


    public Movimiento() {}


    public Movimiento(Long id, String descripcion, Double importe, Categoria categoria, LocalDate fecha, Long usuarioId) {
        this.id = id;
        this.descripcion = descripcion;
        this.importe = importe;
        this.categoria = categoria;
        this.fecha = fecha;
        this.usuarioId = usuarioId;
    }


    public Long getId() {
        return id;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public Double getImporte() {
        return importe;
    }

    public Categoria getCategoria() {
        return categoria;
    }

    public LocalDate getFecha() {
        return fecha;
    }

    public Long getUsuarioId() {
        return usuarioId;
    }


    public void setId(Long id) {
        this.id = id;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public void setImporte(Double importe) {
        this.importe = importe;
    }

    public void setCategoria(Categoria categoria) {
        this.categoria = categoria;
    }

    public void setFecha(LocalDate fecha) {
        this.fecha = fecha;
    }

    public void setUsuarioId(Long usuarioId) {
        this.usuarioId = usuarioId;
    }
}