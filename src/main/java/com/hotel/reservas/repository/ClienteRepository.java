package com.hotel.reservas.repository;

import com.hotel.reservas.model.entity.Cliente;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface ClienteRepository
        extends MongoRepository<Cliente, String> {
}