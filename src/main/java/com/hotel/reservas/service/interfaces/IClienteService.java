package com.hotel.reservas.service.interfaces;

import com.hotel.reservas.dto.request.ClienteRequestDTO;
import com.hotel.reservas.dto.response.ClienteResponseDTO;

import java.util.List;

/**
 * Contrato de la capa de servicio para la gestión de clientes.
 */
public interface IClienteService {
    /* RF001 - Registrar clientes */
    ClienteResponseDTO registrarCliente(ClienteRequestDTO dto);

    /* RF002 - Editar información del cliente */
    ClienteResponseDTO actualizarCliente(String id, ClienteRequestDTO dto);

    /* Eliminar cliente */
    void eliminarCliente(String id);

    /* Consultar clientes */
    List<ClienteResponseDTO> consultarCliente();
}
