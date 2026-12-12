package com.example.fullrepar.controller;

import com.example.fullrepar.dto.ActualizarEstadoSolicitudRequest;
import com.example.fullrepar.dto.CrearSolicitudRequest;
import com.example.fullrepar.dto.SolicitudCotizacionResponse;
import com.example.fullrepar.service.SolicitudCotizacionService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/solicitudes")
@RequiredArgsConstructor
public class SolicitudCotizacionController {

    private final SolicitudCotizacionService solicitudService;

    @PostMapping
    public ResponseEntity<SolicitudCotizacionResponse> crear(
            @Valid @RequestBody CrearSolicitudRequest request) {
        SolicitudCotizacionResponse solicitud = solicitudService.crear(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(solicitud);
    }

    @GetMapping
    public ResponseEntity<List<SolicitudCotizacionResponse>> listar() {
        return ResponseEntity.ok(solicitudService.listar());
    }

    @PutMapping("/{id}/estado")
    public ResponseEntity<SolicitudCotizacionResponse> actualizarEstado(
            @PathVariable Long id,
            @Valid @RequestBody ActualizarEstadoSolicitudRequest request) {
        SolicitudCotizacionResponse solicitud = solicitudService.actualizarEstado(id, request.estado());
        return ResponseEntity.ok(solicitud);
    }
}
