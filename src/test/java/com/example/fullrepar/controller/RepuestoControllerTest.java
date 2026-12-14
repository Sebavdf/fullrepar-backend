package com.example.fullrepar.controller;

import com.example.fullrepar.model.Repuesto;
import com.example.fullrepar.repository.RepuestoRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import java.util.List;
import java.util.Optional;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@ExtendWith(MockitoExtension.class)
class RepuestoControllerTest {

    @Mock
    private RepuestoRepository repuestoRepository;

    private MockMvc mockMvc;

    @BeforeEach
    void setUp() {
        RepuestoController controller = new RepuestoController(repuestoRepository);
        mockMvc = MockMvcBuilders.standaloneSetup(controller).build();
    }

    @Test
    void listarDisponiblesRetornaRepuestosConPrecioEImagen() throws Exception {
        Repuesto rep = Repuesto.builder()
                .id(1L)
                .nombre("Bomba de desagüe universal")
                .estado("Nuevo")
                .descripcion("Compatible LG/Samsung")
                .precio(15000)
                .imagenUrl("data:image/jpeg;base64,/9j/4AAQ")
                .disponible(true)
                .build();

        when(repuestoRepository.findByDisponibleTrue()).thenReturn(List.of(rep));

        mockMvc.perform(get("/api/repuestos"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].id").value(1))
                .andExpect(jsonPath("$[0].nombre").value("Bomba de desagüe universal"))
                .andExpect(jsonPath("$[0].precio").value(15000))
                .andExpect(jsonPath("$[0].imagenUrl").value("data:image/jpeg;base64,/9j/4AAQ"));
    }

    @Test
    void actualizarActualizaPrecioYPreservaDatos() throws Exception {
        Repuesto existente = Repuesto.builder()
                .id(5L)
                .nombre("Presostato")
                .estado("Nuevo")
                .descripcion("Original")
                .precio(12000)
                .imagenUrl("data:image/jpeg;base64,ABC")
                .disponible(true)
                .build();

        when(repuestoRepository.findById(5L)).thenReturn(Optional.of(existente));
        when(repuestoRepository.save(any(Repuesto.class))).thenAnswer(inv -> inv.getArgument(0));

        String payload = """
                {
                  "nombre": "Presostato LG",
                  "estado": "Nuevo",
                  "descripcion": "Original LG",
                  "precio": 18500,
                  "imagenUrl": "data:image/jpeg;base64,ABC",
                  "disponible": true
                }
                """;

        mockMvc.perform(put("/api/repuestos/5")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(payload))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.nombre").value("Presostato LG"))
                .andExpect(jsonPath("$.precio").value(18500))
                .andExpect(jsonPath("$.imagenUrl").value("data:image/jpeg;base64,ABC"));

        verify(repuestoRepository).save(any(Repuesto.class));
    }

    @Test
    void actualizarConservaPrecioAnteriorSiNoVieneEnPayload() throws Exception {
        Repuesto existente = Repuesto.builder()
                .id(6L)
                .nombre("Bomba")
                .estado("Nuevo")
                .descripcion("Desc")
                .precio(14000)
                .disponible(true)
                .build();

        when(repuestoRepository.findById(6L)).thenReturn(Optional.of(existente));
        when(repuestoRepository.save(any(Repuesto.class))).thenAnswer(inv -> inv.getArgument(0));

        String payloadSinPrecio = """
                {
                  "nombre": "Bomba actualizada",
                  "estado": "Nuevo",
                  "descripcion": "Desc actualizada",
                  "disponible": true
                }
                """;

        mockMvc.perform(put("/api/repuestos/6")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(payloadSinPrecio))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.precio").value(14000));
    }

    @Test
    void eliminarRetorna404SiNoExiste() throws Exception {
        when(repuestoRepository.existsById(99L)).thenReturn(false);

        mockMvc.perform(delete("/api/repuestos/99"))
                .andExpect(status().isNotFound());
    }
}
