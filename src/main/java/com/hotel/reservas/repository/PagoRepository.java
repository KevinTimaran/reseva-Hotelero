package com.hotel.reservas.repository;

import com.hotel.reservas.model.entity.Pago;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface PagoRepository
        extends MongoRepository<Pago, String> {
}