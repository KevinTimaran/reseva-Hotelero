package com.hotel.reservas.service.interfaces;

import com.hotel.reservas.dto.response.HabitacionResponseDTO;

import java.util.List;

public interface IDisponibilidadService {
    /* RF004 - Consultar disponibilidad de habitaciones */
    List<HabitacionResponseDTO> consultarDisponibilidad();
}
