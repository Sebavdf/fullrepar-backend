package com.example.fullrepar.model;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Embeddable
@Getter
@NoArgsConstructor
public class ServicioSolicitado {

    @Column(name = "codigo_servicio", nullable = false)
    private String codigo;

    @Column(name = "nombre_servicio", nullable = false)
    private String nombre;

    public ServicioSolicitado(String codigo, String nombre) {
        this.codigo = codigo;
        this.nombre = nombre;
    }
}
