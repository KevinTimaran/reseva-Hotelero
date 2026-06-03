package com.hotel.reservas.repository;

import com.hotel.reservas.model.entity.Recepcionista;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface RecepcionistaRepository
        extends MongoRepository<Recepcionista, String> {
}