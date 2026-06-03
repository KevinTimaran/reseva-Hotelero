package com.hotel.reservas.controller;

import com.hotel.reservas.dto.request.ServicioAdicionalRequestDTO;
import com.hotel.reservas.dto.response.ServicioAdicionalResponseDTO;
import com.hotel.reservas.service.interfaces.IServicioAdicionalService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Controlador para la gestión de servicios adicionales.
 */
@RestController
@RequestMapping("/api/servicios")
@RequiredArgsConstructor
public class ServicioAdicionalController {

    private final IServicioAdicionalService servicioAdicionalService;

    /**
     * Registra un nuevo servicio adicional.
     */
    @PostMapping("/")
    public ResponseEntity<ServicioAdicionalResponseDTO> asociarServicio(@RequestBody ServicioAdicionalRequestDTO request) {
        return ResponseEntity.ok(servicioAdicionalService.asociarServicio(request));
    }

    /**
     * Obtiene la lista de todos los servicios adicionales.
     */
    @GetMapping("/")
    public ResponseEntity<List<ServicioAdicionalResponseDTO>> consultarServicios() {
        return ResponseEntity.ok(servicioAdicionalService.consultarServicios());
    }
}
