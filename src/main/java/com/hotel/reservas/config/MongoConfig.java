package com.hotel.reservas.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.data.mongodb.repository.config.EnableMongoRepositories;

/**
 * Configuración mínima y base para Spring Data MongoDB.
 * La conexión (URI, BD) se inyecta automáticamente vía application.properties.
 */
@Configuration
@EnableMongoRepositories(basePackages = "com.hotel.reservas.repository")
public class MongoConfig {
    
    // Espacio preparado para futuros custom converters, beans de MongoClient 
    // o habilitar @EnableMongoAuditing si se requiere en el futuro.
    
}
