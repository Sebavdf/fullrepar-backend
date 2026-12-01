package com.example.fullrepar.model;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDateTime;

@Entity
@Table(name = "solicitudes_retiro")
@Data
public class SolicitudRetiro {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String nombre;

    @Column(nullable = false)
    private String telefono;

    @Column(nullable = false)
    private String direccion;

    @Column(length = 500)
    private String mensaje;

    private String estadoRetiro = "Pendiente";

    private LocalDateTime fechaSolicitud = LocalDateTime.now();
}