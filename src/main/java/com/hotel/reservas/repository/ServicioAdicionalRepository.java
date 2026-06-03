package com.hotel.reservas.repository;

import com.hotel.reservas.model.entity.ServicioAdicional;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface ServicioAdicionalRepository
        extends MongoRepository<ServicioAdicional, String> {
}