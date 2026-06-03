package com.hotel.reservas.repository;

import com.hotel.reservas.model.entity.Habitacion;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface HabitacionRepository
        extends MongoRepository<Habitacion, String> {
}
