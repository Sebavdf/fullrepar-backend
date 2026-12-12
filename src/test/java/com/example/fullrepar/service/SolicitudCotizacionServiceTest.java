package com.example.fullrepar.service;

import com.example.fullrepar.dto.CrearSolicitudRequest;
import com.example.fullrepar.dto.SolicitudCotizacionResponse;
import com.example.fullrepar.model.SolicitudCotizacion;
import com.example.fullrepar.repository.SolicitudCotizacionRepository;
import org.junit.jupiter.api.Test;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoInteractions;
import static org.mockito.Mockito.when;

class SolicitudCotizacionServiceTest {

    @Test
    void creaSolicitudConServiciosCatalogadosYEstadoPendiente() {
        SolicitudCotizacionRepository repository = mock(SolicitudCotizacionRepository.class);
        when(repository.save(any(SolicitudCotizacion.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        SolicitudCotizacionResponse response = new SolicitudCotizacionService(repository).crear(
                new CrearSolicitudRequest(
                        "  Ana Pérez ",
                        "  +56912345678 ",
                        " La Florida ",
                        " No centrifuga ",
                        List.of("lavado", "electronica")
                )
        );

        assertEquals("Ana Pérez", response.nombreCliente());
        assertEquals("+56912345678", response.telefono());
        assertEquals("La Florida", response.comuna());
        assertEquals("PENDIENTE", response.estado().name());
        assertEquals(List.of("lavado", "electronica"),
                response.servicios().stream().map(SolicitudCotizacionResponse.ServicioResponse::codigo).toList());
        assertEquals("Servicio Técnico Lavadoras y Secadoras", response.servicios().get(0).nombre());
        verify(repository).save(any(SolicitudCotizacion.class));
    }

    @Test
    void rechazaCodigosDeServicioDesconocidos() {
        SolicitudCotizacionRepository repository = mock(SolicitudCotizacionRepository.class);

        assertThrows(ResponseStatusException.class, () ->
                new SolicitudCotizacionService(repository).crear(
                        new CrearSolicitudRequest("Ana", "123", "La Florida", "Falla", List.of("servicio-invalido"))
                )
        );

        verifyNoInteractions(repository);
    }

    @Test
    void rechazaServiciosDuplicados() {
        SolicitudCotizacionRepository repository = mock(SolicitudCotizacionRepository.class);

        assertThrows(ResponseStatusException.class, () ->
                new SolicitudCotizacionService(repository).crear(
                        new CrearSolicitudRequest("Ana", "123", "La Florida", "Falla", List.of("lavado", "lavado"))
                )
        );

        verifyNoInteractions(repository);
    }
}
