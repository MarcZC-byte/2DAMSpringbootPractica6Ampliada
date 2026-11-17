package com.marczc.practica6ampliada.model;

import com.marczc.practica6ampliada.enums.TipoEspecialidad;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

import java.time.LocalDate;

@Entity
@Table(name = "mecanico")
@Data
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class Mecanico {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column
    private String nombre;

    @Column
    private String apellidos;

    @Column
    @Enumerated(EnumType.STRING)
    private TipoEspecialidad especialidad;

    @Column(name = "fecha_contratacion")
    private LocalDate fechaContratacion;

    @Column(name =  "anios_experiencia")
    private int aniosExperiencia;

    public Mecanico(String nombre, String apellidos, TipoEspecialidad especialidad, LocalDate fechaContratacion, int aniosExperiencia) {
        this.nombre = nombre;
        this.apellidos = apellidos;
        this.especialidad = especialidad;
        this.fechaContratacion = fechaContratacion;
        this.aniosExperiencia = aniosExperiencia;
    }
}
