package com.hotel.reservas.service.impl;

import com.hotel.reservas.dto.request.ClienteRequestDTO;
import com.hotel.reservas.dto.response.ClienteResponseDTO;
import com.hotel.reservas.model.entity.Cliente;
import com.hotel.reservas.repository.ClienteRepository;
import com.hotel.reservas.service.interfaces.IClienteService;
import com.hotel.reservas.exception.ResourceNotFoundException;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Gestiona las operaciones relacionadas con clientes.
 */
@Service
public class ClienteService implements IClienteService {

    private final ClienteRepository clienteRepository;

    public ClienteService(ClienteRepository clienteRepository) {
        this.clienteRepository = clienteRepository;
    }

    @Override
    public ClienteResponseDTO registrarCliente(ClienteRequestDTO dto) {
        /* RF001 - Registrar clientes */
        Cliente cliente = new Cliente();
        cliente.setNombre(dto.getNombre());
        cliente.setDocumento(dto.getDocumento());
        cliente.setTelefono(dto.getTelefono());
        cliente.setCorreo(dto.getCorreo());
        
        Cliente guardado = clienteRepository.save(cliente);
        
        return new ClienteResponseDTO(guardado.getId(), guardado.getNombre(), guardado.getDocumento(), guardado.getTelefono(), guardado.getCorreo());
    }

    @Override
    public ClienteResponseDTO actualizarCliente(String id, ClienteRequestDTO dto) {
        /* RF002 - Editar información del cliente */
        Cliente cliente = clienteRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Cliente no encontrado"));
        
        cliente.setNombre(dto.getNombre());
        cliente.setDocumento(dto.getDocumento());
        cliente.setTelefono(dto.getTelefono());
        cliente.setCorreo(dto.getCorreo());
        
        Cliente guardado = clienteRepository.save(cliente);
        
        return new ClienteResponseDTO(guardado.getId(), guardado.getNombre(), guardado.getDocumento(), guardado.getTelefono(), guardado.getCorreo());
    }

    @Override
    public void eliminarCliente(String id) {
        if (clienteRepository.existsById(id)) {
            clienteRepository.deleteById(id);
        }
    }

    @Override
    public List<ClienteResponseDTO> consultarCliente() {
        /* Consultar todos los clientes */
        List<Cliente> clientes = clienteRepository.findAll();
        
        List<ClienteResponseDTO> responseList = new ArrayList<>();
        for (Cliente c : clientes) {
            responseList.add(new ClienteResponseDTO(c.getId(), c.getNombre(), c.getDocumento(), c.getTelefono(), c.getCorreo()));
        }
        return responseList;
    }
}