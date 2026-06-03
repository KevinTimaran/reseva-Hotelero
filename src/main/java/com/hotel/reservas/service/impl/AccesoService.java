package com.hotel.reservas.service.impl;

import com.hotel.reservas.dto.request.LoginRequestDTO;
import com.hotel.reservas.dto.response.LoginResponseDTO;
import com.hotel.reservas.model.entity.Administrador;
import com.hotel.reservas.model.entity.Recepcionista;
import com.hotel.reservas.repository.AdministradorRepository;
import com.hotel.reservas.repository.RecepcionistaRepository;
import com.hotel.reservas.service.interfaces.IAccesoService;
import com.hotel.reservas.exception.BusinessException;
import org.springframework.stereotype.Service;

import java.util.Optional;

/**
 * Gestiona el acceso de los usuarios al sistema.
 */
@Service
public class AccesoService implements IAccesoService {

    private final AdministradorRepository administradorRepository;
    private final RecepcionistaRepository recepcionistaRepository;

    public AccesoService(AdministradorRepository administradorRepository, RecepcionistaRepository recepcionistaRepository) {
        this.administradorRepository = administradorRepository;
        this.recepcionistaRepository = recepcionistaRepository;
    }

    @Override
    public LoginResponseDTO iniciarSesion(LoginRequestDTO dto) {
        /* RF015 - Iniciar sesión */
        Optional<Administrador> adminOpt = administradorRepository.findAll().stream()
                .filter(a -> a.getCorreo() != null && a.getCorreo().equals(dto.getCorreo()) && a.getContrasena() != null && a.getContrasena().equals(dto.getContrasena()))
                .findFirst();

        if (adminOpt.isPresent()) {
            Administrador admin = adminOpt.get();
            return new LoginResponseDTO(admin.getId(), admin.getNombre(), admin.getCorreo(), "Administrador");
        }

        Optional<Recepcionista> recepOpt = recepcionistaRepository.findAll().stream()
                .filter(r -> r.getCorreo() != null && r.getCorreo().equals(dto.getCorreo()) && r.getContrasena() != null && r.getContrasena().equals(dto.getContrasena()))
                .findFirst();

        if (recepOpt.isPresent()) {
            Recepcionista recep = recepOpt.get();
            return new LoginResponseDTO(recep.getId(), recep.getNombre(), recep.getCorreo(), "Recepcionista");
        }

        throw new BusinessException("Credenciales inválidas");
    }
}
