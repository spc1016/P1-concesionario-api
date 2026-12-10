# Concesionario API

Sergio Peralvarez· 2º DAW · DWES · Proyecto 1

## Tema
API REST con Spring Boot para gestionar una red de **concesionarios** (`Dealership`, recurso principal) y los **coches** en stock (`Car`, recurso secundario). Cada coche pertenece a un único concesionario mediante `dealershipId`. Los datos se almacenan en memoria y se precargan al arrancar (5 concesionarios y 8 coches).

## Cómo arrancarla
```bash
./mvnw spring-boot:run   # en PowerShell: .\mvnw.cmd spring-boot:run
```
La API queda en `http://localhost:8080`. Los datos de ejemplo se cargan al arrancar.

## Endpoints
| Método | Ruta | Qué hace | Respuestas |
|---|---|---|---|
| GET | `/api/v1/dealerships` | Lista todos los concesionarios (filtro opcional `?type=OFFICIAL\|MULTIBRAND\|USED`) | `200` |
| GET | `/api/v1/dealerships/{id}` | Obtiene el detalle de un concesionario por id | `200`, `404` |
| POST | `/api/v1/dealerships` | Crea un concesionario | `201` + `Location`, `400`, `409` |
| PUT | `/api/v1/dealerships/{id}` | Reemplaza todos los datos de un concesionario | `200`, `400`, `404`, `409` |
| DELETE | `/api/v1/dealerships/{id}` | Borra un concesionario | `204`, `404`, `409` |
| GET | `/api/v1/dealerships/{id}/cars` | Lista los coches de un concesionario | `200`, `404` |
| GET | `/api/v1/dealerships/{id}/stats` | *(Ampliación)* Resumen estadístico del concesionario calculado con Streams | `200`, `404` |
| GET | `/api/v1/cars` | Lista los coches; filtros opcionales combinables (`?fuelType=...&year=...&licensePlate=...`) | `200` |
| GET | `/api/v1/cars/{id}` | Obtiene el detalle de un coche por id (incluye `dealershipName`) | `200`, `404` |
| POST | `/api/v1/cars` | Crea un coche en un concesionario (`dealershipId` en el cuerpo) | `201` + `Location`, `400`, `404`, `409` |
| PUT | `/api/v1/cars/{id}` | *(Ampliación)* Reemplaza todos los datos de un coche | `200`, `400`, `404`, `409` |
| DELETE | `/api/v1/cars/{id}` | Borra un coche | `204`, `404` |

## Reglas de negocio
- **404** cuando se pide, modifica o borra un concesionario o coche que no existe (`DealershipNotFoundException`, `CarNotFoundException`), al pedir los coches o estadísticas de un concesionario inexistente, o al crear/modificar un coche con un `dealershipId` que no existe.
- **409** cuando se crea o modifica un concesionario con un nombre ya usado por otro (`DealershipAlreadyExistsException`), cuando se intenta borrar un concesionario que todavía tiene coches (`DealershipHasCarsException`), o cuando se crea/modifica un coche con una matrícula perteneciente a otro coche (`CarAlreadyExistsException`).
- **400** cuando se crea o modifica un concesionario con datos inválidos (`InvalidDealershipException`: nombre, ciudad, dirección o teléfono vacíos, capacidad `<= 0` o `type` nulo) o un coche con datos inválidos (`InvalidCarException`: marca, modelo o matrícula vacíos, año fuera del rango `1900`–año actual, precio `<= 0`, o `fuelType`/`dealershipId` nulos).

## Ampliaciones hechas
- **Endpoint de resumen calculado con Streams (+0,5):** `GET /api/v1/dealerships/{id}/stats` devuelve `DealershipStatsResponse` con total de coches, conteo por tipo de combustible (`Collectors.groupingBy`), precio medio y año medio (devolviendo `0.0` y mapa vacío si el concesionario no tiene coches).
- **`PUT` del recurso secundario (+0,25):** `PUT /api/v1/cars/{id}` con validaciones de `404` (coche o concesionario inexistente), `400` (datos inválidos) y `409` (matrícula duplicada).
- **Filtros opcionales combinados (+0,25):** `GET /api/v1/cars` acepta `fuelType`, `year` y `licensePlate` (`@RequestParam(required = false)`), funcionando sin filtros, individualmente o combinados.

## Decisiones
- **Arquitectura en capas estricta:** los controllers (`DealershipController` y `CarController`) solo inyectan su servicio y nunca usan repositorios ni mappers; toda la lógica de negocio y el lanzamiento de excepciones con `@ResponseStatus` se concentran en la capa `service`.
- **DTOs `record` y mappers:** la API nunca expone los modelos `Dealership` ni `Car`. Se utilizan DTOs resumidos (`DealershipSummaryResponse`, `CarSummaryResponse`) para listados y DTOs completos para el detalle; `CarResponse` añade el campo `dealershipName` consultado desde el concesionario.
- **Repositorios en memoria seguros:** `InMemoryDealershipRepository` e `InMemoryCarRepository` utilizan `ConcurrentHashMap` y `AtomicLong` (`nextId()`) para generar IDs sin colisiones tras borrados y devolver `findAll()` ordenado por `id`.
- **Datos de ejemplo para probar todos los escenarios:** `SampleData` carga 5 concesionarios y 8 coches; el concesionario `5` (*Sol Motores*) no tiene coches para poder probar `DELETE /api/v1/dealerships/5` con `204` y estadísticas vacías.
- **Colección Bruno ordenada:** la carpeta `bruno/` contiene 33 peticiones numeradas (`seq` 1 a 33) que cubren todos los casos de éxito y error de la tabla al ejecutarse en orden con la API recién arrancada.
