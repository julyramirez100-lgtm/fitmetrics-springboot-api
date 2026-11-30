# FitMetrics API - Servicios Web de Autenticación y Mediciones

Backend REST desarrollado en Java 17 con Spring Boot 3.2.5 para el proyecto **FitMetrics** (Programa ADSO - SENA, Ficha 228118).

Incluye los módulos desarrollados para las evidencias:
- **GA7-220501096-AA5-EV01 (Diseño y desarrollo de servicios web - caso):** Servicio web REST de registro e inicio de sesión (`/api/v1/auth`).
- **GA7-220501096-AA3-EV01 (Módulo de mediciones):** Gestión CRUD de mediciones antropométricas (`/api/v1/mediciones`).

## Stack Tecnológico
- Java 17
- Spring Boot 3.2.5 (Spring Web, Spring Data JPA, Validation)
- MySQL 8 (`fit_metrics_db`)
- Maven

## Estructura del Proyecto
- `com.fitmetrics.api.model`: Entidades JPA (`Usuario`, `MedicionHistoria`) alineadas con las tablas `usuarios` y `mediciones_historia`.
- `com.fitmetrics.api.repository`: Repositorios Spring Data JPA (`UsuarioRepository`, `MedicionRepository`).
- `com.fitmetrics.api.dto`: Objetos de transferencia y validaciones (`RegistroRequestDTO`, `LoginRequestDTO`, `AuthResponseDTO`, `MedicionRequestDTO`, `MedicionResponseDTO`).
- `com.fitmetrics.api.service`: Lógica de autenticación con cifrado SHA-256 (`AuthService`) y cálculo de IMC e índice cintura-altura (`MetricsService`).
- `com.fitmetrics.api.controller`: Endpoints REST bajo `/api/v1/auth` y `/api/v1/mediciones`.
- `com.fitmetrics.api.exception`: Manejo centralizado de errores HTTP (`GlobalExceptionHandler`).

## Ejecución Local
1. Configurar credenciales de MySQL en `src/main/resources/application.properties`.
2. Asegurar que la base de datos `fit_metrics_db` esté creada con el script DDL del proyecto (incluyendo los roles iniciales en la tabla `roles`).
3. Ejecutar:
   ```bash
   mvn spring-boot:run
   ```
4. Ejecutar pruebas automatizadas:
   ```bash
   mvn test
   ```

## Endpoints de Autenticación (`GA7-220501096-AA5-EV01`)
- `POST /api/v1/auth/registro` — Registrar usuario (`201 Created` / `409 Conflict` si el correo ya existe)
  - Body JSON: `{ "nombre": "...", "apellido": "...", "email": "...", "password": "..." }`
- `POST /api/v1/auth/login` — Inicio de sesión (`200 OK: "Autenticación satisfactoria"` / `401 Unauthorized: "Error en la autenticación: ..."`)
  - Body JSON: `{ "email": "...", "password": "..." }`

## Endpoints de Mediciones (`GA7-220501096-AA3-EV01`)
- `POST /api/v1/mediciones` — Registrar medición
- `GET /api/v1/mediciones/{id}` — Consultar por ID
- `GET /api/v1/mediciones/usuario/{idUsuario}` — Historial por usuario
- `PUT /api/v1/mediciones/{id}` — Actualizar medición
- `DELETE /api/v1/mediciones/{id}` — Eliminar medición
