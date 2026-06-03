package com.hotel.reservas.model.entity;

import com.hotel.reservas.model.enums.EstadoPago;
import com.hotel.reservas.model.enums.TipoPago;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Document(collection = "pagos")
public class Pago {
    @Id
    private String id;
    private LocalDate fechaPago;
    private Double valorPagado;
    private TipoPago metodoPago;
    private EstadoPago estado;


}
