# 🛠️ API RESTful — Sistema de Gestión de Soporte Técnico

Servicio backend desarrollado con **Java** y **Spring Boot** para gestionar el ciclo de vida de solicitudes de soporte técnico, registro de clientes, administración de técnicos disponibles y asignación de incidencias, aplicando arquitectura en capas, validaciones de entrada y manejo global de excepciones.

---

## 📋 Características Principales

* **Arquitectura en Capas:** Separación clara de responsabilidades (`model`, `dto`, `exception`, `service`, `controller`).
* **Persistencia en Memoria Concurrente:** Uso de `ConcurrentHashMap` y `AtomicLong` para garantizar operaciones seguras ante múltiples peticiones concurrentes sin requerir base de datos externa.
* **Validaciones Declarativas:** Control de integridad de datos de entrada mediante `Jakarta Validation` (`@Valid`, `@NotBlank`, `@Email`, `@Size`, `@NotNull`).
* **Manejo Global de Excepciones:** Respuestas JSON estandarizadas (`400 Bad Request`, `404 Not Found`) centralizadas con `@RestControllerAdvice`.
* **Reglas de Negocio:**
  * Prevención de registros duplicados por correo electrónico en clientes y técnicos.
  * Verificación de existencia de cliente y técnico antes de crear o asignar solicitudes.
  * Validación de disponibilidad del técnico antes de asignarlo a un ticket (`PENDIENTE` $\rightarrow$ `EN_PROCESO`).

---

## 🚀 Tecnologías Utilizadas

* **Java 17+**
* **Spring Boot 3.x** (Spring Web, Spring Boot Validation)
* **Maven** (Gestión de dependencias y construcción)
* **Postman** (Pruebas funcionales de endpoints)

---

## 📂 Estructura del Proyecto

```text
src/main/java/com/zegel/soporte/
├── controller/
│   ├── ClienteController.java
│   ├── TecnicoController.java
│   └── SolicitudController.java
├── dto/
│   ├── ClienteRequestDTO.java
│   ├── TecnicoRequestDTO.java
│   └── SolicitudRequestDTO.java
├── exception/
│   ├── BusinessException.java
│   ├── ResourceNotFoundException.java
│   └── GlobalExceptionHandler.java
├── model/
│   ├── Cliente.java
│   ├── Tecnico.java
│   ├── Solicitud.java
│   ├── EstadoSolicitud.java
│   └── PrioridadSolicitud.java
├── service/
│   ├── ClienteService.java
│   ├── ClienteServiceImpl.java
│   ├── TecnicoService.java
│   ├── TecnicoServiceImpl.java
│   ├── SolicitudService.java
│   └── SolicitudServiceImpl.java
└── SoporteTecnicoApplication.java