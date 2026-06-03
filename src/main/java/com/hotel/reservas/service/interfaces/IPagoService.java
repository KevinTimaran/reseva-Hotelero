package com.hotel.reservas.service.interfaces;

import com.hotel.reservas.dto.request.PagoRequestDTO;
import com.hotel.reservas.dto.response.PagoResponseDTO;

public interface IPagoService {
    /* RF011 - Registrar pagos */
    PagoResponseDTO registrarPago(PagoRequestDTO dto);
}
