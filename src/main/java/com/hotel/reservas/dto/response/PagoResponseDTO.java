package com.hotel.reservas.dto.response;

import com.hotel.reservas.model.enums.EstadoPago;
import com.hotel.reservas.model.enums.TipoPago;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

/**
 * DTO para la respuesta de datos de un pago.
 */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class PagoResponseDTO {
    private String id;
    private LocalDate fechaPago;
    private Double valorPagado;
    private TipoPago metodoPago;
    private EstadoPago estado;
}
