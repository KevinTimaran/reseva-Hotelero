package com.hotel.reservas.service.impl;

import com.hotel.reservas.dto.request.ReservaRequestDTO;
import com.hotel.reservas.dto.response.ReservaResponseDTO;
import com.hotel.reservas.model.entity.Reserva;
import com.hotel.reservas.model.enums.EstadoReserva;
import com.hotel.reservas.repository.ReservaRepository;
import com.hotel.reservas.service.interfaces.IDisponibilidadService;
import com.hotel.reservas.service.interfaces.IReservaService;
import com.hotel.reservas.exception.ResourceNotFoundException;
import com.hotel.reservas.service.interfaces.IServicioAdicionalService;
import com.hotel.reservas.service.interfaces.ITarifaService;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Gestiona las operaciones relacionadas con reservas.
 */
@Service
public class ReservaService implements IReservaService {

    private final ReservaRepository reservaRepository;
    private final IDisponibilidadService disponibilidadService;
    private final ITarifaService tarifaService;
    
    @SuppressWarnings("unused")
    private final IServicioAdicionalService servicioAdicionalService;

    public ReservaService(ReservaRepository reservaRepository,
                          IDisponibilidadService disponibilidadService,
                          ITarifaService tarifaService,
                          IServicioAdicionalService servicioAdicionalService) {
        this.reservaRepository = reservaRepository;
        this.disponibilidadService = disponibilidadService;
        this.tarifaService = tarifaService;
        this.servicioAdicionalService = servicioAdicionalService;
    }

    @Override
    public ReservaResponseDTO crearReserva(ReservaRequestDTO dto) {
        /* RF005 - Crear reservas */
        Reserva reserva = new Reserva();
        reserva.setFechaEntrada(dto.getFechaEntrada());
        reserva.setFechaSalida(dto.getFechaSalida());
        reserva.setNumeroHuespedes(dto.getNumeroHuespedes());
        reserva.setEstado(EstadoReserva.CONFIRMADA);
        reserva.setValorTotal(0.0);
        
        Reserva guardada = reservaRepository.save(reserva);
        
        return new ReservaResponseDTO(guardada.getId(), guardada.getFechaEntrada(), guardada.getFechaSalida(), guardada.getNumeroHuespedes(), guardada.getValorTotal(), guardada.getEstado());
    }

    @Override
    public boolean validarDisponibilidad(String habitacionId) {
        /* RF006 - Validar disponibilidad para reservar */
        return disponibilidadService.consultarDisponibilidad().stream()
                .anyMatch(h -> h.getId() != null && h.getId().equals(habitacionId));
    }

    @Override
    public ReservaResponseDTO actualizarEstado(String reservaId, EstadoReserva estado) {
        /* RF007 - Modificar estado de reserva */
        return reservaRepository.findById(reservaId).map(reserva -> {
            reserva.setEstado(estado);
            Reserva guardada = reservaRepository.save(reserva);
            return new ReservaResponseDTO(guardada.getId(), guardada.getFechaEntrada(), guardada.getFechaSalida(), guardada.getNumeroHuespedes(), guardada.getValorTotal(), guardada.getEstado());
        }).orElseThrow(() -> new ResourceNotFoundException("Reserva no encontrada"));
    }

    @Override
    public void cancelarReserva(String reservaId) {
        /* RF008 - Cancelar reserva */
        if (reservaRepository.existsById(reservaId)) {
            reservaRepository.deleteById(reservaId);
        }
    }

    @Override
    public Double calcularValorTotal(String reservaId) {
        /* RF009 - Calcular valor total de reserva */
        return tarifaService.calcularValorReserva(reservaId);
    }

    @Override
    public List<ReservaResponseDTO> consultarHistorial(String clienteId) {
        /* RF012 - Consultar historial de reservas */
        List<ReservaResponseDTO> responseList = new ArrayList<>();
        
        reservaRepository.findAll().forEach(r -> {
            if (clienteId.equals(r.getClienteId())) {
                responseList.add(new ReservaResponseDTO(r.getId(), r.getFechaEntrada(), r.getFechaSalida(), r.getNumeroHuespedes(), r.getValorTotal(), r.getEstado()));
            }
        });
        
        return responseList.isEmpty() ? Collections.emptyList() : responseList;
    }

    @Override
    public List<ReservaResponseDTO> consultarReservasActivas() {
        /* RF013 - Consultar reservas activas */
        List<ReservaResponseDTO> responseList = new ArrayList<>();
        
        reservaRepository.findAll().forEach(r -> {
            if (!EstadoReserva.CANCELADA.equals(r.getEstado())) {
                responseList.add(new ReservaResponseDTO(r.getId(), r.getFechaEntrada(), r.getFechaSalida(), r.getNumeroHuespedes(), r.getValorTotal(), r.getEstado()));
            }
        });
        
        return responseList.isEmpty() ? Collections.emptyList() : responseList;
    }
}
