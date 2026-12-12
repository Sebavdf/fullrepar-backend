package com.example.fullrepar.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Size;

import java.util.List;

public record CrearSolicitudRequest(
        @NotBlank @Size(max = 120) String nombreCliente,
        @NotBlank @Size(max = 20) String telefono,
        @NotBlank @Size(max = 80) String comuna,
        @NotBlank @Size(max = 1000) String detalleProblema,
        @NotEmpty @Size(max = 4) List<@NotBlank String> servicios
) {
}
