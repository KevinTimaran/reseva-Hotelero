package com.hotel.reservas.controller;

import com.hotel.reservas.dto.request.ClienteRequestDTO;
import com.hotel.reservas.dto.response.ClienteResponseDTO;
import com.hotel.reservas.service.interfaces.IClienteService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Controlador para la gestión de clientes del hotel.
 */
@RestController
@RequestMapping("/api/clientes")
@RequiredArgsConstructor
public class ClienteController {

    private final IClienteService clienteService;

    /**
     * Registra un nuevo cliente.
     */
    @PostMapping("/")
    public ResponseEntity<ClienteResponseDTO> registrarCliente(@RequestBody ClienteRequestDTO request) {
        return ResponseEntity.ok(clienteService.registrarCliente(request));
    }

    /**
     * Actualiza la información de un cliente existente.
     */
    @PutMapping("/{id}")
    public ResponseEntity<ClienteResponseDTO> actualizarCliente(@PathVariable String id, @RequestBody ClienteRequestDTO request) {
        return ResponseEntity.ok(clienteService.actualizarCliente(id, request));
    }

    /**
     * Elimina un cliente por su ID.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarCliente(@PathVariable String id) {
        clienteService.eliminarCliente(id);
        return ResponseEntity.noContent().build();
    }

    /**
     * Obtiene el listado de todos los clientes.
     */
    @GetMapping("/")
    public ResponseEntity<List<ClienteResponseDTO>> consultarClientes() {
        return ResponseEntity.ok(clienteService.consultarCliente());
    }
}
