package com.hotel.reservas.service.impl;

import com.hotel.reservas.dto.response.HabitacionResponseDTO;
import com.hotel.reservas.model.entity.Habitacion;
import com.hotel.reservas.repository.HabitacionRepository;
import com.hotel.reservas.repository.ReservaRepository;
import com.hotel.reservas.service.interfaces.IDisponibilidadService;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Gestiona la disponibilidad de las habitaciones.
 */
@Service
public class DisponibilidadService implements IDisponibilidadService {

    @SuppressWarnings("unused")
    private final ReservaRepository reservaRepository;
    private final HabitacionRepository habitacionRepository;

    public DisponibilidadService(ReservaRepository reservaRepository, HabitacionRepository habitacionRepository) {
        this.reservaRepository = reservaRepository;
        this.habitacionRepository = habitacionRepository;
    }

    @Override
    public List<HabitacionResponseDTO> consultarDisponibilidad() {
        /* RF004 - Consultar disponibilidad de habitaciones */
        List<Habitacion> habitaciones = habitacionRepository.findAll();
        
        List<HabitacionResponseDTO> responseList = new ArrayList<>();
        for (Habitacion h : habitaciones) {
            responseList.add(new HabitacionResponseDTO(h.getId(), h.getNumero(), h.getTipo(), h.getCapacidad(), h.getPrecioNoche(), h.getEstado()));
        }
        
        return responseList;
    }
}
