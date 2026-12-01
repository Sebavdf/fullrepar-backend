package com.example.fullrepar.controller;

import com.example.fullrepar.model.SolicitudRetiro;
import com.example.fullrepar.repository.SolicitudRetiroRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/retiros")
@RequiredArgsConstructor
public class SolicitudRetiroController {

    private final SolicitudRetiroRepository retiroRepository;

    // Público: guarda la solicitud desde el formulario sin pedir token
    @PostMapping
    public ResponseEntity<SolicitudRetiro> crearSolicitud(@RequestBody SolicitudRetiro solicitud) {
        solicitud.setEstadoRetiro("Pendiente");
        return ResponseEntity.status(HttpStatus.CREATED).body(retiroRepository.save(solicitud));
    }

    // Protegido por JWT: ver todas las solicitudes recibidas
    @GetMapping
    public ResponseEntity<List<SolicitudRetiro>> listarTodas() {
        return ResponseEntity.ok(retiroRepository.findAllByOrderByFechaSolicitudDesc());
    }

    // Protegido por JWT: actualizar estado (Pendiente -> Coordinado -> Retirado)
    @PutMapping("/{id}/estado")
    public ResponseEntity<SolicitudRetiro> actualizarEstado(@PathVariable Long id, @RequestBody String nuevoEstado) {
        return retiroRepository.findById(id)
                .map(retiro -> {
                    retiro.setEstadoRetiro(nuevoEstado.replace("\"", ""));
                    return ResponseEntity.ok(retiroRepository.save(retiro));
                })
                .orElse(ResponseEntity.notFound().build());
    }

    // Protegido por JWT: eliminar solicitud
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        if (!retiroRepository.existsById(id)) return ResponseEntity.notFound().build();
        retiroRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}