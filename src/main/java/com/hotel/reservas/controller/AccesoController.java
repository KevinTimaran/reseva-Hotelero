package com.hotel.reservas.controller;

import com.hotel.reservas.dto.request.LoginRequestDTO;
import com.hotel.reservas.dto.response.LoginResponseDTO;
import com.hotel.reservas.service.interfaces.IAccesoService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * Controlador para la gestión de acceso de usuarios.
 */
@RestController
@RequestMapping("/api/acceso")
@RequiredArgsConstructor
public class AccesoController {

    private final IAccesoService accesoService;

    /**
     * Autentica un usuario en el sistema.
     */
    @PostMapping("/login")
    public ResponseEntity<LoginResponseDTO> login(@RequestBody LoginRequestDTO request) {
        LoginResponseDTO response = accesoService.iniciarSesion(request);
        return ResponseEntity.ok(response);
    }
}
