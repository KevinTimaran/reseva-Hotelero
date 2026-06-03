package com.hotel.reservas.service.impl;

import com.hotel.reservas.repository.HabitacionRepository;
import com.hotel.reservas.repository.ServicioAdicionalRepository;
import com.hotel.reservas.service.interfaces.ITarifaService;
import org.springframework.stereotype.Service;

/**
 * Gestiona el cálculo de tarifas y valores de reserva.
 */
@Service
public class TarifaService implements ITarifaService {

    @SuppressWarnings("unused")
    private final HabitacionRepository habitacionRepository;
    
    @SuppressWarnings("unused")
    private final ServicioAdicionalRepository servicioAdicionalRepository;

    public TarifaService(HabitacionRepository habitacionRepository, ServicioAdicionalRepository servicioAdicionalRepository) {
        this.habitacionRepository = habitacionRepository;
        this.servicioAdicionalRepository = servicioAdicionalRepository;
    }

    @Override
    public Double calcularValorReserva(String reservaId) {
        /* RF009 - Calcular valor total de reserva */
        return 0.0;
    }
}
