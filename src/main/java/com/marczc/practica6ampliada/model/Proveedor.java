package com.marczc.practica6ampliada.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

@Entity
@Table(name = "proveedor")
@Data
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class Proveedor {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column
    private String nombre;

    @Column(unique = true)
    private String cif;

    @Column
    private String telefono;

    @Column(nullable = true)
    private String email;

    @Column
    private boolean activo;

    public Proveedor(String nombre, String cif, String telefono, String email, boolean activo) {
        this.nombre = nombre;
        this.cif = cif;
        this.telefono = telefono;
        this.email = email;
        this.activo = activo;
    }
}
