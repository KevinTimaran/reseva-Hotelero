package com.hotel.reservas.external;

import org.springframework.stereotype.Component;

import java.util.UUID;
import java.util.logging.Logger;

/**
 * Simulación de pasarela de pagos externa para fines académicos.
 */
@Component
public class SistemaPago {

    private static final Logger logger = Logger.getLogger(SistemaPago.class.getName());

    /**
     * Simula la validación y autorización de un pago con una entidad externa.
     */
    public boolean procesarPago(Double valor, String metodoPago) {
        logger.info("Enviando petición a pasarela de pagos simulada...");
        logger.info("Procesando pago de: $" + valor + " mediante: " + metodoPago);
        
        // Simulación básica: se aprueba si el valor es válido y mayor a 0
        boolean pagoAprobado = valor != null && valor > 0;
        
        if (pagoAprobado) {
            logger.info("Pago autorizado exitosamente.");
        } else {
            logger.warning("El pago fue rechazado por fondos insuficientes o valor inválido.");
        }
        
        return pagoAprobado;
    }

    /**
     * Genera un identificador único de transacción como comprobante del banco.
     */
    public String generarCodigoTransaccion() {
        String codigoTransaccion = UUID.randomUUID().toString();
        logger.info("Código de transacción generado: " + codigoTransaccion);
        return codigoTransaccion;
    }
}
