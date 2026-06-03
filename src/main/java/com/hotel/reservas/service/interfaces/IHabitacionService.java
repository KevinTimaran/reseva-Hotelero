package com.hotel.reservas.service.interfaces;

import com.hotel.reservas.dto.request.HabitacionRequestDTO;
import com.hotel.reservas.dto.response.HabitacionResponseDTO;

import java.util.List;

public interface IHabitacionService {
    /* RF003 - Registrar habitaciones */
    HabitacionResponseDTO registrarHabitacion(HabitacionRequestDTO dto);

    /* Actualizar información de una habitación */
    HabitacionResponseDTO actualizarHabitacion(String id, HabitacionRequestDTO dto);

    /* RF004 - Consultar disponibilidad de habitaciones */
    List<HabitacionResponseDTO> consultarDisponibilidad();
}
