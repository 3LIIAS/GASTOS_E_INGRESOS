package com.Gestor.gastos.Transaccion.infrastructure;

import com.Gestor.gastos.Transaccion.domain.Categoria;
import jakarta.persistence.*;

import java.time.LocalDate;

@Entity
@Table(name = "Transacciones")
public class TransaccionEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String descripcion;

    private Double importe;

    @Enumerated(EnumType.STRING)
    private Categoria categoria;

    private LocalDate fecha;

    private Long usuarioId;


    public TransaccionEntity() {}

    public TransaccionEntity(Long id, String descripcion, Double importe, Categoria categoria, LocalDate fecha, Long usuarioId) {
        this.id = id;
        this.descripcion = descripcion;
        this.importe = importe;
        this.categoria = categoria;
        this.fecha = fecha;
        this.usuarioId = usuarioId;
    }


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