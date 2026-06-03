package com.hotel.reservas.service.interfaces;

import com.hotel.reservas.dto.request.ReservaRequestDTO;
import com.hotel.reservas.dto.response.ReservaResponseDTO;
import com.hotel.reservas.model.enums.EstadoReserva;

import java.util.List;

public interface IReservaService {
    /* RF005 - Crear reservas */
    ReservaResponseDTO crearReserva(ReservaRequestDTO dto);

    /* RF006 - Validar disponibilidad para reservar */
    boolean validarDisponibilidad(String habitacionId);

    /* RF007 - Modificar estado de reserva */
    ReservaResponseDTO actualizarEstado(String reservaId, EstadoReserva estado);

    /* RF008 - Cancelar reserva */
    void cancelarReserva(String reservaId);

    /* RF009 - Calcular valor total de reserva */
    Double calcularValorTotal(String reservaId);

    /* RF012 - Consultar historial de reservas */
    List<ReservaResponseDTO> consultarHistorial(String clienteId);

    /* RF013 - Consultar reservas activas */
    List<ReservaResponseDTO> consultarReservasActivas();
}
