package com.hotel.reservas.repository;

import com.hotel.reservas.model.entity.Reserva;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface ReservaRepository
        extends MongoRepository<Reserva, String> {
}