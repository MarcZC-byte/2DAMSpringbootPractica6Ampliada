package com.marczc.practica6ampliada.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

@Entity
@Table(name = "vehiculo")
@Data
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class Vehiculo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true, length = 8)
    private String matricula;

    @Column
    private String marca;

    @Column
    private String modelo;

    @Column(name = "anio_fabricacion")
    private int anioFabricacion;

    @Column(nullable = false)
    private int kilometraje;

    public Vehiculo(String matricula, String marca, String modelo, int anioFabricacion, int kilometraje) {
        this.matricula = matricula;
        this.marca = marca;
        this.modelo = modelo;
        this.anioFabricacion = anioFabricacion;
        this.kilometraje = kilometraje;
    }
}
