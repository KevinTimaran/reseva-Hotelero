package com.hotel.reservas.service.interfaces;

import com.hotel.reservas.dto.request.ServicioAdicionalRequestDTO;
import com.hotel.reservas.dto.response.ServicioAdicionalResponseDTO;

import java.util.List;

public interface IServicioAdicionalService {
    /* RF010 - Asociar servicios adicionales */
    ServicioAdicionalResponseDTO asociarServicio(ServicioAdicionalRequestDTO dto);

    /* Consultar todos los servicios */
    List<ServicioAdicionalResponseDTO> consultarServicios();
}
