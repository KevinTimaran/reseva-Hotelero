package com.hotel.reservas.controller;

import com.hotel.reservas.dto.request.ReservaRequestDTO;
import com.hotel.reservas.dto.response.ReservaResponseDTO;
import com.hotel.reservas.model.enums.EstadoReserva;
import com.hotel.reservas.service.interfaces.IReservaService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Controlador para la gestión de reservas.
 */
@RestController
@RequestMapping("/api/reservas")
@RequiredArgsConstructor
public class ReservaController {

    private final IReservaService reservaService;

    /**
     * Crea una nueva reserva en el sistema.
     */
    @PostMapping("/")
    public ResponseEntity<ReservaResponseDTO> crearReserva(@RequestBody ReservaRequestDTO request) {
        return ResponseEntity.ok(reservaService.crearReserva(request));
    }

    /**
     * Actualiza el estado de una reserva específica.
     */
    @PutMapping("/{id}/estado")
    public ResponseEntity<ReservaResponseDTO> actualizarEstado(@PathVariable String id, @RequestParam EstadoReserva estado) {
        return ResponseEntity.ok(reservaService.actualizarEstado(id, estado));
    }

    /**
     * Cancela una reserva existente.
     */
    @PutMapping("/{id}/cancelar")
    public ResponseEntity<Void> cancelarReserva(@PathVariable String id) {
        reservaService.cancelarReserva(id);
        return ResponseEntity.noContent().build();
    }

    /**
     * Obtiene el historial de reservas de un cliente específico.
     */
    @GetMapping("/historial/{clienteId}")
    public ResponseEntity<List<ReservaResponseDTO>> consultarHistorial(@PathVariable String clienteId) {
        return ResponseEntity.ok(reservaService.consultarHistorial(clienteId));
    }

    /**
     * Obtiene el listado de todas las reservas activas.
     */
    @GetMapping("/activas")
    public ResponseEntity<List<ReservaResponseDTO>> consultarActivas() {
        return ResponseEntity.ok(reservaService.consultarReservasActivas());
    }
}
