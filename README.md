# API de Gestión de Pólizas

## Módulo 2 – Prueba Técnica Práctica

Este repositorio contiene la implementación del Módulo 2. El proyecto expone una API REST para la gestión de pólizas y riesgos, aplicando arquitectura hexagonal con principios de Clean Architecture, reglas de negocio definidas y un mock externo para registro de eventos al CORE.

> **Nota:** Esta implementación corresponde a un monolito con arquitectura hexagonal, coherente con los principios planteados en el Módulo 1. En un entorno de producción, cada servicio se desplegaría de forma independiente siguiendo la arquitectura de microservicios descrita.

---

## Tecnologías Utilizadas

- Java 17 y Spring Boot 4.0.3
- Spring Data JPA + H2 Database (en memoria)
- Lombok
- SpringDoc OpenAPI (Swagger)

---

## Configuración y Ejecución

```bash
git clone https://github.com/gabriela0821/policy-management-api.git
cd policy-management-api
mvn spring-boot:run
```

- **Puerto:** `8080`
- **Swagger UI:** [http://localhost:8080/swagger-ui.html](http://localhost:8080/swagger-ui.html)

---

## Seguridad

Todos los endpoints requieren el siguiente header:

| Header | Valor |
|--------|-------|
| `x-api-key` | `123456` |

---

## Endpoints

| Método | Endpoint | Descripción |
|--------|----------|-------------|
| GET | `/polizas` | Listar pólizas por tipo y estado |
| POST | `/polizas/crear` | Crear una nueva póliza |
| POST | `/polizas/{id}/renovar` | Renovar póliza: incrementa canon y prima según IPC |
| POST | `/polizas/{id}/cancelar` | Cancelar póliza y todos sus riesgos asociados |
| GET | `/polizas/{id}/riesgos` | Listar riesgos activos de una póliza |
| POST | `/polizas/{id}/riesgos` | Agregar riesgo (solo pólizas colectivas pueden tener múltiples riesgos) |
| POST | `/riesgos/{id}/cancelar` | Cancelar un riesgo específico |
| POST | `/core-mock/evento` | Mock: registra intento de envío de evento al CORE |

---

## Reglas de Negocio

- Una póliza individual solo puede tener 1 riesgo.
- No se puede renovar una póliza cancelada.
- La cancelación de una póliza cancela todos sus riesgos.
- Solo las pólizas colectivas pueden pueden tener múltiples riesgos.

---

## Estructura del Proyecto

```
com.insurance.policymanagement
├── domain
│   ├── enums          → PolicyType, PolicyStatus, RiskStatus
│   ├── model          → Policy, Risk, PolicyRisk, AuditableModel
│   └── repository     → PolicyRepository, RiskRepository, PolicyRiskRepository
├── application
│   ├── dto            → PolicyDtoRequest, PolicyDtoResponse, RiskDtoRequest, RiskDtoResponse
│   ├── mapper         → PolicyDtoMapper, RiskDtoMapper
│   ├── service        → PolicyService, RiskService
│   ├── usecase        → PolicyServiceImpl, RiskServiceImpl
│   └── exception      → BusinessException
├── infrastructure
│   └── persistence
│       ├── entity     → PolicyEntity, RiskEntity, PolicyRiskEntity
│       ├── mapper     → PolicyMapper, RiskMapper
│       └── repository → JpaPolicyRepository, PolicyRepositoryImpl (y equivalentes)
├── api
│   ├── config         → SwaggerConfig
│   ├── controller     → PolicyController, RiskController, CoreMockController
│   ├── security       → ApiKeyFilter
│   └── exception      → GlobalExceptionHandler
├── DataInitializer.java
└── PolicyManagementApiApplication.java
```

---

## Notas Adicionales

- El IPC se configura en `application.properties` mediante `business.ipc-rate`.
- El endpoint `/core-mock/evento` solo registra en logs el intento de envío al CORE.
- Swagger permite probar todos los endpoints de forma interactiva.
