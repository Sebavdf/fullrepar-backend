package com.example.fullrepar.service;

import com.example.fullrepar.dto.CrearSolicitudRequest;
import com.example.fullrepar.dto.SolicitudCotizacionResponse;
import com.example.fullrepar.model.EstadoSolicitud;
import com.example.fullrepar.model.ServicioCotizable;
import com.example.fullrepar.model.ServicioSolicitado;
import com.example.fullrepar.model.SolicitudCotizacion;
import com.example.fullrepar.repository.SolicitudCotizacionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.ArrayList;

@Service
@RequiredArgsConstructor
public class SolicitudCotizacionService {

    private final SolicitudCotizacionRepository solicitudRepository;

    @Transactional
    public SolicitudCotizacionResponse crear(CrearSolicitudRequest request) {
        if (request.servicios().stream().distinct().count() != request.servicios().size()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "No se permiten servicios duplicados");
        }

        List<ServicioSolicitado> servicios = request.servicios().stream()
                .map(codigo -> {
                    try {
                        ServicioCotizable servicio = ServicioCotizable.desdeCodigo(codigo);
                        return new ServicioSolicitado(servicio.getCodigo(), servicio.getNombre());
                    } catch (IllegalArgumentException exception) {
                        throw new ResponseStatusException(HttpStatus.BAD_REQUEST, exception.getMessage());
                    }
                })
                .toList();

        SolicitudCotizacion solicitud = new SolicitudCotizacion();
        solicitud.setNombreCliente(request.nombreCliente().trim());
        solicitud.setTelefono(request.telefono().trim());
        solicitud.setComuna(request.comuna().trim());
        solicitud.setDetalleProblema(request.detalleProblema().trim());
        solicitud.setEstado(EstadoSolicitud.PENDIENTE);
        solicitud.setServicios(new ArrayList<>(servicios));

        return SolicitudCotizacionResponse.desde(solicitudRepository.save(solicitud));
    }

    @Transactional(readOnly = true)
    public List<SolicitudCotizacionResponse> listar() {
        return solicitudRepository.findAllByOrderByFechaCreacionDesc().stream()
                .map(SolicitudCotizacionResponse::desde)
                .toList();
    }

    @Transactional
    public SolicitudCotizacionResponse actualizarEstado(Long id, EstadoSolicitud estado) {
        SolicitudCotizacion solicitud = solicitudRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Solicitud no encontrada"));

        solicitud.setEstado(estado);
        return SolicitudCotizacionResponse.desde(solicitudRepository.save(solicitud));
    }
}
