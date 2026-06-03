package com.hotel.reservas.dto.response;

import com.hotel.reservas.model.enums.EstadoHabitacion;
import com.hotel.reservas.model.enums.TipoHabitacion;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * DTO para la respuesta de datos de una habitación.
 */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class HabitacionResponseDTO {
    private String id;
    private Integer numero;
    private TipoHabitacion tipoHabitacion;
    private Integer capacidad;
    private Double precioNoche;
    private EstadoHabitacion estado;
}
