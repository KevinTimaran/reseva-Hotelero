package com.hotel.reservas.service.impl;

import com.hotel.reservas.dto.request.ServicioAdicionalRequestDTO;
import com.hotel.reservas.dto.response.ServicioAdicionalResponseDTO;
import com.hotel.reservas.model.entity.ServicioAdicional;
import com.hotel.reservas.repository.ServicioAdicionalRepository;
import com.hotel.reservas.service.interfaces.IServicioAdicionalService;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

/**
 * Gestiona los servicios adicionales ofrecidos en el hotel.
 */
@Service
public class ServicioAdicionalService implements IServicioAdicionalService {

    private final ServicioAdicionalRepository servicioAdicionalRepository;

    public ServicioAdicionalService(ServicioAdicionalRepository servicioAdicionalRepository) {
        this.servicioAdicionalRepository = servicioAdicionalRepository;
    }

    @Override
    public ServicioAdicionalResponseDTO asociarServicio(ServicioAdicionalRequestDTO dto) {
        /* RF010 - Asociar servicios adicionales */
        ServicioAdicional servicio = new ServicioAdicional();
        servicio.setNombre(dto.getNombre());
        servicio.setPrecio(dto.getPrecio());

        ServicioAdicional guardado = servicioAdicionalRepository.save(servicio);

        return new ServicioAdicionalResponseDTO(guardado.getId(), guardado.getNombre(), guardado.getPrecio());
    }

    @Override
    public List<ServicioAdicionalResponseDTO> consultarServicios() {
        /* Consultar todos los servicios adicionales */
        List<ServicioAdicional> servicios = servicioAdicionalRepository.findAll();

        List<ServicioAdicionalResponseDTO> responseList = new ArrayList<>();
        for (ServicioAdicional s : servicios) {
            responseList.add(new ServicioAdicionalResponseDTO(s.getId(), s.getNombre(), s.getPrecio()));
        }

        return responseList;
    }
}
