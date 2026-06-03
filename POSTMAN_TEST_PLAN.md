API Test Plan - Sistema Gestión Reservas Hoteleras

Resumen: Inventario de endpoints, documentación de cada endpoint, casos de prueba positivos y negativos, variables de entorno y orden recomendado de ejecución.

Variables de entorno (Postman):
- baseUrl: http://localhost:8080
- userId, clienteId, habitacionId, reservaId, notExistingReservaId, notExistingClienteId

Colecciones (carpetas): Acceso, Usuarios, Clientes, Habitaciones, Reservas, Servicios Adicionales, Pagos

Inventario de Endpoints (extraído del código):

1) Acceso
- POST /api/acceso/login
  - Request DTO: LoginRequestDTO { correo, contrasena }
  - Response DTO: LoginResponseDTO { id, nombre, correo, tipoUsuario }
  - Posibles errores: BusinessException (Credenciales inválidas) -> 400

2) Usuarios
- POST /api/usuarios/
  - Request DTO: UsuarioRequestDTO { nombre, correo, contrasena, tipoUsuario }
  - Response DTO: UsuarioResponseDTO { id, nombre, correo, tipoUsuario }

- GET /api/usuarios/
  - Response: List<UsuarioResponseDTO>

- DELETE /api/usuarios/{id}
  - Response: 204 No Content

3) Clientes
- POST /api/clientes/
  - Request: ClienteRequestDTO { nombre, documento, telefono, correo }
  - Response: ClienteResponseDTO { id, nombre, documento, telefono, correo }

- PUT /api/clientes/{id}
  - Request: ClienteRequestDTO
  - Response: ClienteResponseDTO
  - Errores: ResourceNotFoundException -> 404

- DELETE /api/clientes/{id}
  - Response: 204

- GET /api/clientes/
  - Response: List<ClienteResponseDTO>

4) Habitaciones
- POST /api/habitaciones/
  - Request: HabitacionRequestDTO { numero, tipoHabitacion, capacidad, precioNoche }
  - Response: HabitacionResponseDTO { id, numero, tipoHabitacion, capacidad, precioNoche, estado }

- PUT /api/habitaciones/{id}
  - Request: HabitacionRequestDTO
  - Response: HabitacionResponseDTO
  - Errores: ResourceNotFoundException -> 404

- GET /api/habitaciones/disponibles
  - Response: List<HabitacionResponseDTO>

5) Reservas
- POST /api/reservas/
  - Request: ReservaRequestDTO { fechaEntrada (yyyy-MM-dd), fechaSalida, numeroHuespedes }
  - Response: ReservaResponseDTO { id, fechaEntrada, fechaSalida, numeroHuespedes, valorTotal, estado }

- PUT /api/reservas/{id}/estado?estado=VALUE
  - RequestParam: EstadoReserva (ENUM)
  - Response: ReservaResponseDTO
  - Errores: ResourceNotFoundException -> 404

- PUT /api/reservas/{id}/cancelar
  - Response: 204

- GET /api/reservas/historial/{clienteId}
  - Response: List<ReservaResponseDTO>

- GET /api/reservas/activas
  - Response: List<ReservaResponseDTO>

6) Servicios Adicionales
- POST /api/servicios/
  - Request: ServicioAdicionalRequestDTO { nombre, precio }
  - Response: ServicioAdicionalResponseDTO { id, nombre, precio }

- GET /api/servicios/
  - Response: List<ServicioAdicionalResponseDTO>

7) Pagos
- POST /api/pagos/
  - Request: PagoRequestDTO { valorPagado, metodoPago }
  - Response: PagoResponseDTO { id, fechaPago, valorPagado, metodoPago, estado }
  - Errores: BusinessException posible para pagos inválidos


Casos de prueba positivos (por carpeta) - ejemplos incluidos en la colección Postman.
Casos de prueba negativos - incluidos en la colección Postman.

Orden recomendado de ejecución:
1. Login
2. Crear Usuario
3. Crear Cliente
4. Crear Habitacion
5. Crear Reserva
6. Crear Servicio Adicional
7. Registrar Pago
8. Consultar Historial

Inconsistencias detectadas (resumen):
- Enum `TipoHabitacion` contiene `SUIETE` (posible typo: SUITE). Recomendación: corregir.
- Enum `TipoPago` contiene typos: `TERJETA`, `TRANFERENCIA` (posibles typos: TARJETA, TRANSFERENCIA). Recomendación: corregir.
- En la carpeta de services algunos métodos devolvían null; se reemplazaron por excepciones (ResourceNotFoundException, BusinessException).
- No se detectaron endpoints sin implementación en `controller`.
- No se detectaron DTOs no utilizados (se usaron en controllers/services).

Archivos generados:
- `Sistema Gestion Reservas Hoteleras.postman_collection.json`
- `Postman Environment - Reservas Hoteleras.postman_environment.json`
- `POSTMAN_TEST_PLAN.md`


Limitaciones y notas finales:
- No se crean tests automáticos; entrego la colección y el plan manual para Postman.
- No se inventaron endpoints: todo proviene del código fuente.
- Para ejecutar las pruebas, inicia la app (`./mvnw spring-boot:run`) y usa la colección con el environment.


