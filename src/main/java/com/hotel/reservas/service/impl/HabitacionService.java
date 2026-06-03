package com.hotel.reservas.service.impl;

import com.hotel.reservas.dto.request.HabitacionRequestDTO;
import com.hotel.reservas.dto.response.HabitacionResponseDTO;
import com.hotel.reservas.model.entity.Habitacion;
import com.hotel.reservas.model.enums.EstadoHabitacion;
import com.hotel.reservas.repository.HabitacionRepository;
import com.hotel.reservas.service.interfaces.IHabitacionService;
import com.hotel.reservas.exception.ResourceNotFoundException;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Gestiona las operaciones de las habitaciones.
 */
@Service
public class HabitacionService implements IHabitacionService {

    private final HabitacionRepository habitacionRepository;

    public HabitacionService(HabitacionRepository habitacionRepository) {
        this.habitacionRepository = habitacionRepository;
    }

    @Override
    public HabitacionResponseDTO registrarHabitacion(HabitacionRequestDTO dto) {
        /* RF003 - Registrar habitaciones */
        Habitacion habitacion = new Habitacion();
        habitacion.setNumero(dto.getNumero());
        habitacion.setTipo(dto.getTipoHabitacion());
        habitacion.setCapacidad(dto.getCapacidad());
        habitacion.setPrecioNoche(dto.getPrecioNoche());
        habitacion.setEstado(EstadoHabitacion.DISPONIBLE);
        
        Habitacion guardada = habitacionRepository.save(habitacion);
        
        return new HabitacionResponseDTO(guardada.getId(), guardada.getNumero(), guardada.getTipo(), guardada.getCapacidad(), guardada.getPrecioNoche(), guardada.getEstado());
    }

    @Override
    public HabitacionResponseDTO actualizarHabitacion(String id, HabitacionRequestDTO dto) {
        /* Actualizar información de habitación */
        Habitacion habitacion = habitacionRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Habitación no encontrada"));
        
        habitacion.setNumero(dto.getNumero());
        habitacion.setTipo(dto.getTipoHabitacion());
        habitacion.setCapacidad(dto.getCapacidad());
        habitacion.setPrecioNoche(dto.getPrecioNoche());
        
        Habitacion guardada = habitacionRepository.save(habitacion);
        
        return new HabitacionResponseDTO(guardada.getId(), guardada.getNumero(), guardada.getTipo(), guardada.getCapacidad(), guardada.getPrecioNoche(), guardada.getEstado());
    }

    @Override
    public List<HabitacionResponseDTO> consultarDisponibilidad() {
        /* RF004 - Consultar disponibilidad de habitaciones */
        List<HabitacionResponseDTO> disponibles = new ArrayList<>();
        
        habitacionRepository.findAll().forEach(h -> {
            if (EstadoHabitacion.DISPONIBLE.equals(h.getEstado())) {
                disponibles.add(new HabitacionResponseDTO(h.getId(), h.getNumero(), h.getTipo(), h.getCapacidad(), h.getPrecioNoche(), h.getEstado()));
            }
        });
        
        return disponibles.isEmpty() ? Collections.emptyList() : disponibles;
    }
}
