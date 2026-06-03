package com.hotel.reservas.service.interfaces;

import com.hotel.reservas.dto.request.UsuarioRequestDTO;
import com.hotel.reservas.dto.response.UsuarioResponseDTO;

import java.util.List;

public interface IUsuarioService {
    /* RF014 - Gestionar usuarios (Registrar administrador) */
    UsuarioResponseDTO registrarAdministrador(UsuarioRequestDTO dto);

    /* RF014 - Gestionar usuarios (Registrar recepcionista) */
    UsuarioResponseDTO registrarRecepcionista(UsuarioRequestDTO dto);

    /* RF014 - Gestionar usuarios (Consultar todos) */
    List<UsuarioResponseDTO> consultarUsuarios();

    /* RF014 - Gestionar usuarios (Eliminar administrador) */
    void eliminarAdministrador(String id);

    /* RF014 - Gestionar usuarios (Eliminar recepcionista) */
    void eliminarRecepcionista(String id);
}
