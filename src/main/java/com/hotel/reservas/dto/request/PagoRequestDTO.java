package com.hotel.reservas.dto.request;

import com.hotel.reservas.model.enums.TipoPago;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * DTO para la petición de registro de un pago.
 */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class PagoRequestDTO {
    private Double valorPagado;
    private TipoPago metodoPago;
}
