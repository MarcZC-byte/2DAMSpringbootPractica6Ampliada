package com.marczc.practica6ampliada.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

import java.math.BigDecimal;

@Entity
@Table(name = "pieza")
@Data
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class Pieza {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column
    private String nombre;

    @Column(unique = true, length = 6)
    private String codigo;

    @Column(precision = 6, scale = 2)
    private BigDecimal precio;

    @Column
    private int stock;

    @Column
    private boolean disponible;

    public Pieza(String nombre, String codigo, double precio, int stock, boolean disponible) {
        this.nombre = nombre;
        this.codigo = codigo;
        this.precio = BigDecimal.valueOf(precio);
        this.stock = stock;
        this.disponible = disponible;
    }
}
