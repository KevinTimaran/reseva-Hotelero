package com.hotel.reservas.repository;

import com.hotel.reservas.model.entity.Administrador;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface AdministradorRepository
        extends MongoRepository<Administrador, String> {
}