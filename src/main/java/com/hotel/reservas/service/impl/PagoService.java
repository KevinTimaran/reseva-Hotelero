package com.hotel.reservas.service.impl;

import com.hotel.reservas.dto.request.PagoRequestDTO;
import com.hotel.reservas.dto.response.PagoResponseDTO;
import com.hotel.reservas.model.entity.Pago;
import com.hotel.reservas.model.enums.EstadoPago;
import com.hotel.reservas.repository.PagoRepository;
import com.hotel.reservas.service.interfaces.IPagoService;
import com.hotel.reservas.service.interfaces.IReservaService;
import org.springframework.stereotype.Service;

import java.time.LocalDate;

/**
 * Gestiona las operaciones de pago de reservas.
 */
@Service
public class PagoService implements IPagoService {

    private final PagoRepository pagoRepository;
    
    @SuppressWarnings("unused")
    private final IReservaService reservaService;

    public PagoService(PagoRepository pagoRepository, IReservaService reservaService) {
        this.pagoRepository = pagoRepository;
        this.reservaService = reservaService;
    }

    @Override
    public PagoResponseDTO registrarPago(PagoRequestDTO dto) {
        /* RF011 - Registrar pagos */
        Pago pago = new Pago();
        pago.setValorPagado(dto.getValorPagado());
        pago.setMetodoPago(dto.getMetodoPago());
        pago.setFechaPago(LocalDate.now());
        pago.setEstado(EstadoPago.PAGADO);
        
        Pago guardado = pagoRepository.save(pago);
        
        return new PagoResponseDTO(guardado.getId(), guardado.getFechaPago(), guardado.getValorPagado(), guardado.getMetodoPago(), guardado.getEstado());
    }
}
