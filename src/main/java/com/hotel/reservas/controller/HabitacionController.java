package com.hotel.reservas.controller;

import com.hotel.reservas.dto.request.HabitacionRequestDTO;
import com.hotel.reservas.dto.response.HabitacionResponseDTO;
import com.hotel.reservas.service.interfaces.IHabitacionService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Controlador para la gestión de habitaciones del hotel.
 */
@RestController
@RequestMapping("/api/habitaciones")
@RequiredArgsConstructor
public class HabitacionController {

    private final IHabitacionService habitacionService;

    /**
     * Registra una nueva habitación.
     */
    @PostMapping("/")
    public ResponseEntity<HabitacionResponseDTO> registrarHabitacion(@RequestBody HabitacionRequestDTO request) {
        return ResponseEntity.ok(habitacionService.registrarHabitacion(request));
    }

    /**
     * Actualiza la información de una habitación existente.
     */
    @PutMapping("/{id}")
    public ResponseEntity<HabitacionResponseDTO> actualizarHabitacion(@PathVariable String id, @RequestBody HabitacionRequestDTO request) {
        return ResponseEntity.ok(habitacionService.actualizarHabitacion(id, request));
    }

    /**
     * Obtiene la lista de habitaciones disponibles para reservar.
     */
    @GetMapping("/disponibles")
    public ResponseEntity<List<HabitacionResponseDTO>> consultarDisponibles() {
        return ResponseEntity.ok(habitacionService.consultarDisponibilidad());
    }
}
