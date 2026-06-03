package com.hotel.reservas.dto.response;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * DTO para la respuesta de datos de un servicio adicional.
 */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ServicioAdicionalResponseDTO {
    private String id;
    private String nombre;
    private Double precio;
}
