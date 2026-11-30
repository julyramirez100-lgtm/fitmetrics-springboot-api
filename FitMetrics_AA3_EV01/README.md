# FitMetrics API - Servicios Web de Autenticación y Mediciones

Backend REST en Java 17 con Spring Boot 3 para el proyecto **FitMetrics** (Programa ADSO - SENA, Ficha 228118).

Incluye:
- **GA7-220501096-AA5-EV01:** Servicio web de registro e inicio de sesión (`/api/v1/auth`).
- **GA7-220501096-AA3-EV01:** Módulo CRUD de mediciones antropométricas (`/api/v1/mediciones`).

## Tecnologías
- Java 17
- Spring Boot 3.2.5 (Web, Data JPA, Validation)
- MySQL 8 (`fit_metrics_db`)
- Maven

## Paquetes principales
- `com.fitmetrics.api.model`: Entidades JPA (`Usuario`, `MedicionHistoria`).
- `com.fitmetrics.api.repository`: Repositorios JPA (`UsuarioRepository`, `MedicionRepository`).
- `com.fitmetrics.api.dto`: DTOs de entrada/salida y validaciones.
- `com.fitmetrics.api.service`: Lógica de autenticación (`AuthService`) y mediciones (`MetricsService`).
- `com.fitmetrics.api.controller`: Controladores REST (`/api/v1/auth` y `/api/v1/mediciones`).
- `com.fitmetrics.api.exception`: Manejo global de errores (`GlobalExceptionHandler`).

## Ejecución local
1. Configurar usuario y contraseña de MySQL en `src/main/resources/application.properties`.
2. Crear la base de datos `fit_metrics_db` ejecutando el script SQL del proyecto.
3. Ejecutar:
   ```bash
   mvn spring-boot:run
   ```
4. Pruebas unitarias:
   ```bash
   mvn test
   ```

## Endpoints

### Autenticación (`GA7-220501096-AA5-EV01`)
- `POST /api/v1/auth/registro` - Registrar usuario (`201 Created` / `409 Conflict` si el correo ya existe)
- `POST /api/v1/auth/login` - Iniciar sesión (`200 OK: Autenticación satisfactoria` / `401 Unauthorized: Error en la autenticación`)

### Mediciones (`GA7-220501096-AA3-EV01`)
- `POST /api/v1/mediciones` - Registrar medición
- `GET /api/v1/mediciones/{id}` - Consultar por ID
- `GET /api/v1/mediciones/usuario/{idUsuario}` - Historial por usuario
- `PUT /api/v1/mediciones/{id}` - Actualizar medición
- `DELETE /api/v1/mediciones/{id}` - Eliminar medición
