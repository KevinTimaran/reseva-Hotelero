package com.hotel.reservas.dto.request;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * DTO para la petición de registro de un servicio adicional.
 */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ServicioAdicionalRequestDTO {
    private String nombre;
    private Double precio;
}
