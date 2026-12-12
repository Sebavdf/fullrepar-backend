package com.example.fullrepar.dto;

import com.example.fullrepar.model.EstadoSolicitud;
import com.example.fullrepar.model.ServicioSolicitado;
import com.example.fullrepar.model.SolicitudCotizacion;

import java.time.LocalDateTime;
import java.util.List;

public record SolicitudCotizacionResponse(
        Long id,
        String nombreCliente,
        String telefono,
        String comuna,
        String detalleProblema,
        EstadoSolicitud estado,
        LocalDateTime fechaCreacion,
        List<ServicioResponse> servicios
) {
    public static SolicitudCotizacionResponse desde(SolicitudCotizacion solicitud) {
        List<ServicioResponse> servicios = solicitud.getServicios().stream()
                .map(ServicioResponse::desde)
                .toList();

        return new SolicitudCotizacionResponse(
                solicitud.getId(),
                solicitud.getNombreCliente(),
                solicitud.getTelefono(),
                solicitud.getComuna(),
                solicitud.getDetalleProblema(),
                solicitud.getEstado(),
                solicitud.getFechaCreacion(),
                servicios
        );
    }

    public record ServicioResponse(String codigo, String nombre) {
        private static ServicioResponse desde(ServicioSolicitado servicio) {
            return new ServicioResponse(servicio.getCodigo(), servicio.getNombre());
        }
    }
}
