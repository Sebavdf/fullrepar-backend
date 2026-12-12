package com.example.fullrepar.dto;

import com.example.fullrepar.model.EstadoSolicitud;
import jakarta.validation.constraints.NotNull;

public record ActualizarEstadoSolicitudRequest(
        @NotNull EstadoSolicitud estado
) {
}
