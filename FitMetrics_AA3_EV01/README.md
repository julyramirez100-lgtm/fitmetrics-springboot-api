# FitMetrics API - Módulo de Mediciones Antropométricas

Backend REST desarrollado en Java 17 con Spring Boot 3 para la gestión del historial de mediciones corporales del proyecto **FitMetrics** (Programa ADSO - SENA).

## Stack Tecnológico
- Java 17
- Spring Boot 3.2.5 (Spring Web, Spring Data JPA, Validation)
- MySQL 8 (`fit_metrics_db`)
- Maven

## Estructura del Proyecto
- `com.fitmetrics.api.model`: Entidades JPA (`Usuario`, `MedicionHistoria`) alineadas con las tablas `usuarios` y `mediciones_historia`.
- `com.fitmetrics.api.repository`: Repositorios Spring Data JPA.
- `com.fitmetrics.api.dto`: Objetos de transferencia y validaciones de entrada/salida.
- `com.fitmetrics.api.service`: Lógica CRUD y cálculo de IMC e índice cintura-altura (ICA).
- `com.fitmetrics.api.controller`: Endpoints REST bajo `/api/v1/mediciones`.
- `com.fitmetrics.api.exception`: Manejo centralizado de errores HTTP.

## Ejecución Local
1. Configurar credenciales de MySQL en `src/main/resources/application.properties`.
2. Asegurar que la base de datos `fit_metrics_db` esté creada con el script DDL del proyecto.
3. Ejecutar:
   ```bash
   mvn spring-boot:run
   ```

## Endpoints
- `POST /api/v1/mediciones` - Registrar medición
- `GET /api/v1/mediciones/{id}` - Consultar por ID
- `GET /api/v1/mediciones/usuario/{idUsuario}` - Historial por usuario
- `PUT /api/v1/mediciones/{id}` - Actualizar medición
- `DELETE /api/v1/mediciones/{id}` - Eliminar medición
