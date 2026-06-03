package com.hotel.reservas.model.entity;

import com.hotel.reservas.model.enums.EstadoReserva;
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
@Document(collection = "reservas")
public class Reserva {

    @Id
    private String id;
    private LocalDate fechaEntrada;
    private LocalDate fechaSalida;
    private Integer numeroHuespedes;
    private Double valorTotal;
    private EstadoReserva estado;
    
    // Relación con Cliente
    private String clienteId;

    public Double calcularValorTotal() {
        return valorTotal;
    }

    public void cancelarReserva() {
    }

    public void actualizarEstado(EstadoReserva estado) {
        this.estado = estado;
    }
}
