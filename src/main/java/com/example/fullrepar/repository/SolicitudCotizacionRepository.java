package com.example.fullrepar.repository;

import com.example.fullrepar.model.SolicitudCotizacion;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface SolicitudCotizacionRepository extends JpaRepository<SolicitudCotizacion, Long> {
    List<SolicitudCotizacion> findAllByOrderByFechaCreacionDesc();
}
