package com.hotel.reservas.service.interfaces;

import com.hotel.reservas.dto.request.LoginRequestDTO;
import com.hotel.reservas.dto.response.LoginResponseDTO;

public interface IAccesoService {
    /* RF015 - Iniciar sesión */
    LoginResponseDTO iniciarSesion(LoginRequestDTO dto);
}
