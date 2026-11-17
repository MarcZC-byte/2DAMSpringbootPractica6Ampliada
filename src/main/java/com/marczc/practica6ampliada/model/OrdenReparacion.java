package com.marczc.practica6ampliada.model;

import com.marczc.practica6ampliada.enums.TipoEstado;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "orden_reparacion")
@Data
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class OrdenReparacion {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column
    private String descripcion;

    @Column(name = "fecha_entrada")
    private LocalDate fechaEntrada;

    @Column
    @Enumerated(EnumType.STRING)
    private TipoEstado estado;

    @Column(precision = 7, scale = 2, name = "coste_estimado")
    private BigDecimal costeEstimado;

    public OrdenReparacion(String descripcion, LocalDate fechaEntrada, TipoEstado estado, double costeEstimado) {
        this.descripcion = descripcion;
        this.fechaEntrada = fechaEntrada;
        this.estado = estado;
        this.costeEstimado = BigDecimal.valueOf(costeEstimado);
    }
}
