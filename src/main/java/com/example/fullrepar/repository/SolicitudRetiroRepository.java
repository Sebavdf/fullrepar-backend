package com.example.fullrepar.repository;

import com.example.fullrepar.model.SolicitudRetiro;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface SolicitudRetiroRepository extends JpaRepository<SolicitudRetiro, Long> {
    List<SolicitudRetiro> findAllByOrderByFechaSolicitudDesc();
}