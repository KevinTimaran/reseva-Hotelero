package com.hotel.reservas.controller;

import com.hotel.reservas.dto.request.UsuarioRequestDTO;
import com.hotel.reservas.dto.response.UsuarioResponseDTO;
import com.hotel.reservas.service.interfaces.IUsuarioService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Controlador para la gestión de usuarios del sistema.
 */
@RestController
@RequestMapping("/api/usuarios")
@RequiredArgsConstructor
public class UsuarioController {

    private final IUsuarioService usuarioService;

    /**
     * Registra un nuevo usuario en el sistema.
     */
    @PostMapping("/")
    public ResponseEntity<UsuarioResponseDTO> registrarUsuario(@RequestBody UsuarioRequestDTO request) {
        // Se asume registro de administrador por defecto; podría ajustarse según el rol requerido.
        UsuarioResponseDTO response = usuarioService.registrarAdministrador(request);
        return ResponseEntity.ok(response);
    }

    /**
     * Consulta el listado completo de usuarios registrados.
     */
    @GetMapping("/")
    public ResponseEntity<List<UsuarioResponseDTO>> consultarUsuarios() {
        return ResponseEntity.ok(usuarioService.consultarUsuarios());
    }

    /**
     * Elimina un usuario especificando su ID.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarUsuario(@PathVariable String id) {
        usuarioService.eliminarAdministrador(id);
        return ResponseEntity.noContent().build();
    }
}
