package com.hotel.reservas.controller;

import com.hotel.reservas.dto.request.PagoRequestDTO;
import com.hotel.reservas.dto.response.PagoResponseDTO;
import com.hotel.reservas.service.interfaces.IPagoService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

/**
 * Controlador para la gestión de pagos.
 */
@RestController
@RequestMapping("/api/pagos")
@RequiredArgsConstructor
public class PagoController {

    private final IPagoService pagoService;

    /**
     * Registra un nuevo pago en el sistema.
     */
    @PostMapping("/")
    public ResponseEntity<PagoResponseDTO> registrarPago(@RequestBody PagoRequestDTO request) {
        return ResponseEntity.ok(pagoService.registrarPago(request));
    }

}
