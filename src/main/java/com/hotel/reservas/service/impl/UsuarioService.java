package com.hotel.reservas.service.impl;

import com.hotel.reservas.dto.request.UsuarioRequestDTO;
import com.hotel.reservas.dto.response.UsuarioResponseDTO;
import com.hotel.reservas.model.entity.Administrador;
import com.hotel.reservas.model.entity.Recepcionista;
import com.hotel.reservas.repository.AdministradorRepository;
import com.hotel.reservas.repository.RecepcionistaRepository;
import com.hotel.reservas.service.interfaces.IUsuarioService;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

/**
 * Gestiona las operaciones de los usuarios en el sistema.
 */
@Service
public class UsuarioService implements IUsuarioService {

    private final AdministradorRepository administradorRepository;
    private final RecepcionistaRepository recepcionistaRepository;

    public UsuarioService(AdministradorRepository administradorRepository, RecepcionistaRepository recepcionistaRepository) {
        this.administradorRepository = administradorRepository;
        this.recepcionistaRepository = recepcionistaRepository;
    }

    @Override
    public UsuarioResponseDTO registrarAdministrador(UsuarioRequestDTO dto) {
        /* RF014 - Gestionar usuarios */
        Administrador admin = new Administrador();
        admin.setNombre(dto.getNombre());
        admin.setCorreo(dto.getCorreo());
        admin.setContrasena(dto.getContrasena());
        
        Administrador guardado = administradorRepository.save(admin);
        
        return new UsuarioResponseDTO(guardado.getId(), guardado.getNombre(), guardado.getCorreo(), "Administrador");
    }

    @Override
    public UsuarioResponseDTO registrarRecepcionista(UsuarioRequestDTO dto) {
        /* RF014 - Gestionar usuarios */
        Recepcionista recep = new Recepcionista();
        recep.setNombre(dto.getNombre());
        recep.setCorreo(dto.getCorreo());
        recep.setContrasena(dto.getContrasena());
        
        Recepcionista guardado = recepcionistaRepository.save(recep);
        
        return new UsuarioResponseDTO(guardado.getId(), guardado.getNombre(), guardado.getCorreo(), "Recepcionista");
    }

    @Override
    public List<UsuarioResponseDTO> consultarUsuarios() {
        /* RF014 - Gestionar usuarios */
        List<UsuarioResponseDTO> responseList = new ArrayList<>();
        
        for (Administrador admin : administradorRepository.findAll()) {
            responseList.add(new UsuarioResponseDTO(admin.getId(), admin.getNombre(), admin.getCorreo(), "Administrador"));
        }
        for (Recepcionista recep : recepcionistaRepository.findAll()) {
            responseList.add(new UsuarioResponseDTO(recep.getId(), recep.getNombre(), recep.getCorreo(), "Recepcionista"));
        }
        
        return responseList;
    }

    @Override
    public void eliminarAdministrador(String id) {
        if (administradorRepository.existsById(id)) {
            administradorRepository.deleteById(id);
        }
    }

    @Override
    public void eliminarRecepcionista(String id) {
        if (recepcionistaRepository.existsById(id)) {
            recepcionistaRepository.deleteById(id);
        }
    }
}
