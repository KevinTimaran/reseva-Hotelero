package com.hotel.reservas.dto.request;

import com.hotel.reservas.model.enums.TipoHabitacion;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * DTO para la petición de registro de una habitación.
 */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class HabitacionRequestDTO {
    private Integer numero;
    private TipoHabitacion tipoHabitacion;
    private Integer capacidad;
    private Double precioNoche;
}
