package com.hotel.reservas.model.entity;

import com.hotel.reservas.model.enums.EstadoHabitacion;
import com.hotel.reservas.model.enums.TipoHabitacion;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;


@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Document (collection = "habitaciones")
public class Habitacion {
    @Id
    private String id;
    private Integer numero;
    private TipoHabitacion tipo;
    private Integer capacidad;
    private Double precioNoche;
    private EstadoHabitacion estado;
}
