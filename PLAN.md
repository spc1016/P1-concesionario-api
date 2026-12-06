# Plan de implementación — P1 Concesionario API

Checklist paso a paso para completar los requisitos obligatorios del proyecto y las **ampliaciones necesarias para llegar al 10** (+1 punto en total: `0,25` PUT secundario + `0,25` filtros combinados + `0,50` endpoint `stats` con Streams).

---

## Fase 1: Terminar endpoints obligatorios y regla 409 de concesionarios

### 1.1 `CarController` (`/api/v1/cars`)
- [x] Crear/completar `src/main/java/com/joyfe/concesionario/controller/CarController.java` inyectando únicamente `CarService` por constructor (nunca repositorios).
- [x] **Endpoint 7 + ampliación filtros combinados (+0,25)**:
  - `GET /api/v1/cars` con `@RequestParam(required = false) FuelType fuelType`, `@RequestParam(required = false) Integer year` y `@RequestParam(required = false) String licensePlate`.
  - Devuelve `List<CarSummaryResponse>` (`200 OK`). Debe funcionar sin filtros, con uno solo o combinados.
- [x] **Endpoint 8**:
  - `GET /api/v1/cars/{id}` → llama a `carService.findById(id)` → `200 OK` / `404 Not Found`.
- [x] **Endpoint 9**:
  - `POST /api/v1/cars` → llama a `carService.create(request)` → devuelve `ResponseEntity.created(location).body(created)` (`201 Created` + cabecera `Location` con `ServletUriComponentsBuilder`).
  - Errores ya gestionados en `CarService`: `404` si el concesionario no existe, `400` si fallan año/precio/campos obligatorios, `409` si la matrícula ya existe.
- [x] **Ampliación `PUT` de recurso secundario (+0,25)**:
  - `PUT /api/v1/cars/{id}` → llama a `carService.replace(id, request)` → `200 OK` / `404` / `400` / `409`.
- [x] **Endpoint 10**:
  - `DELETE /api/v1/cars/{id}` con `@ResponseStatus(HttpStatus.NO_CONTENT)` → llama a `carService.delete(id)` → `204 No Content` / `404 Not Found`.

### 1.2 Completar `DealershipController` y `DealershipService`
- [x] **Endpoint 6** en `DealershipController.java`:
  - Inyectar `CarService` en el constructor de `DealershipController` (o exponerlo vía `DealershipService`).
  - Añadir `@GetMapping("/{id}/cars")` que devuelva `List<CarSummaryResponse>` llamando a `carService.findByDealershipId(id)` (`200 OK` / `404 Not Found` si el concesionario no existe).
- [x] **Regla `409` al borrar concesionario con coches** en `DealershipService.java`:
  - Inyectar `CarRepository` en `DealershipService`.
  - En `delete(Long id)` (donde está el `TODO`), contar cuántos coches tienen `car.dealershipId().equals(id)`.
  - Si hay alguno (`> 0`), lanzar `new DealershipHasCarsException(id, count)` (`409 Conflict`).
- [x] *(Opcional recomendable)* Enriquecer `CarResponse` con `String dealershipName`:
  - Añadir `String dealershipName` al record `CarResponse`.
  - Actualizar `CarMapper.toResponse(Car car, String dealershipName)` y pasar el nombre del concesionario desde `CarService`.

> **Commit sugerido:** `Completar CarController, subrecurso de coches y regla 409 al borrar concesionarios`

---

## Fase 2: Ampliación +0,5 puntos para llegar al 10 (`GET /api/v1/dealerships/{id}/stats`)

> **Por qué esta ampliación:** suma **0,5 puntos** (junto con `PUT /api/v1/cars/{id}` y los filtros combinados ya alcanzas el máximo de **1,0 punto** de ampliaciones) y no obliga a modificar el modelo `Car`, los DTOs existentes ni `SampleData`.

- [x] **Crear el DTO record** `src/main/java/com/joyfe/concesionario/dto/DealershipStatsResponse.java` con campos calculados, por ejemplo:
  - `Long dealershipId`
  - `String dealershipName`
  - `int totalCars`
  - `Map<FuelType, Long> carsByFuelType`
  - `double averagePrice`
  - `double averageYear` *(o `double totalInventoryValue`)*
- [x] **Implementar el cálculo con Java Streams** en `DealershipService` (por ejemplo, `DealershipStatsResponse getStats(Long id)`):
  - Buscar el concesionario con `getDealership(id)` (lanza `404` si no existe).
  - Obtener los coches del concesionario filtrando `carRepository.findAll()` por `car.dealershipId().equals(id)`.
  - Calcular con Streams:
    - `carsByFuelType`: `cars.stream().collect(Collectors.groupingBy(Car::fuelType, Collectors.counting()))`
    - `averagePrice`: `cars.stream().mapToDouble(Car::price).average().orElse(0.0)`
    - `averageYear`: `cars.stream().mapToInt(Car::year).average().orElse(0.0)`
  - Comprobar que si el concesionario no tiene coches (ej. ID `5`, *Sol Motores*), devuelve `200 OK` con `totalCars: 0`, mapa vacío `{}` y medias `0.0` sin dividir entre cero.
- [x] **Exponer el endpoint** en `DealershipController`:
  - `@GetMapping("/{id}/stats")` → devuelve `DealershipStatsResponse` (`200 OK` / `404 Not Found`).

> **Commit sugerido:** `Añadir endpoint de estadísticas de concesionario calculadas con Streams`

---

## Fase 3: Limpieza de restos de la biblioteca

El enunciado exige que **no queden clases de la biblioteca** (`Book`, `Member`, `Loan`, `Library`).

- [x] **Borrar clases Java sobrantes**:
  - `controller/HelloController.java` y `controller/LibraryInfoController.java`
  - `config/LibraryConfig.java` y `config/LibraryProperties.java` (y el paquete `config/` si queda vacío y no usas `CorsConfig`)
  - `model/Book.java`, `model/Genre.java` y `model/MembershipType.java`
  - `exception/LoanLimitExceededException.java`, `exception/LoanNotFoundException.java`, `exception/MemberHasLoansException.java` y `exception/NoCopiesAvailableException.java`
- [x] **Limpiar imports sin usar**:
  - `CarMapper.java` (import de `Book`)
  - `CarRepository.java` (imports de `Book` y `Genre`)
  - `InMemoryCarRepository.java` (import de `Dealership`)
- [x] **Renombrar clases y referencias**:
  - Renombrar `LibraryApiApplication.java` → `ConcesionarioApiApplication.java` (y `LibraryApiApplicationTests.java` → `ConcesionarioApiApplicationTests.java`) usando *Refactor → Rename*.
  - *(Opcional)* Corregir typo `DealerhipRepository` → `DealershipRepository` con *Refactor → Rename*.
  - En `src/main/resources/application.yml`: eliminar el bloque `library:` (líneas 10–26).
  - En `src/main/resources/application-dev.yml`: cambiar `com.joyfe.library` por `com.joyfe.concesionario` y `logs/library-api.log` por `logs/concesionario-api.log`.
- [x] **Borrar archivos residuales de la solución base**:
  - Carpeta `requests/`
  - Ficheros `salida-concurrency-e0606.txt`, `salida-concurrency-s0605.txt`, `salida-delete-create-e0606.txt`, `salida-delete-create-s0605.txt`
- [x] Hacer *Find in Files* buscando `Book`, `Member`, `Loan` y `Library` para verificar que no queda ninguna referencia.

> **Commit sugerido:** `Eliminar clases y configuración residuales de la biblioteca`

---

## Fase 4: Completar y probar la colección Bruno (`bruno/`)

Con la API recién arrancada (`.\mvnw.cmd spring-boot:run`), crear/actualizar y probar todas las peticiones en orden:

- [x] **Concesionarios (pendiente)**:
  - Renombrar `TODO-05c_DELETE_DEALERSHIP_409.yml` → `05c_DELETE_DEALERSHIP_409.yml` y apuntar a `/api/v1/dealerships/1` (tiene coches → `409 Conflict`).
  - Verificar que `05_DELETE_DEALERSHIP_204.yml` borra `/api/v1/dealerships/5` (*Sol Motores*, sin coches → `204 No Content`).
- [x] **Endpoint 6 — Subrecurso**:
  - `06_GET_DEALERSHIP_CARS_200` → `GET /api/v1/dealerships/1/cars` (`200`)
  - `06b_GET_DEALERSHIP_CARS_404` → `GET /api/v1/dealerships/999/cars` (`404`)
- [x] **Endpoint 7 — Listado y filtros combinados (+0,25)**:
  - `07_GET_CARS_200` → `GET /api/v1/cars` (`200`, los 8 coches)
  - `07b_GET_CARS_FUEL_200` → `GET /api/v1/cars?fuelType=HYBRID` (`200`)
  - `07c_GET_CARS_COMBINED_200` → `GET /api/v1/cars?fuelType=HYBRID&year=2023` (`200`)
- [x] **Endpoint 8 — Coche por ID**:
  - `08_GET_CAR_200` → `GET /api/v1/cars/1` (`200`)
  - `08b_GET_CAR_404` → `GET /api/v1/cars/999` (`404`)
- [x] **Endpoint 9 — Alta de coche**:
  - `09_POST_CAR_201` → `POST /api/v1/cars` con datos válidos y `dealershipId: 1` (`201` + cabecera `Location`)
  - `09b_POST_CAR_DEALERSHIP_404` → `POST /api/v1/cars` con `dealershipId: 999` (`404`)
  - `09c_POST_CAR_INVALID_400` → `POST /api/v1/cars` con `price: -100` o `year: 1800` (`400`)
  - `09d_POST_CAR_DUPLICATE_409` → `POST /api/v1/cars` con matrícula repetida (`1234KLM`) (`409`)
- [x] **Ampliación PUT coche (+0,25)**:
  - `09e_PUT_CAR_200` → `PUT /api/v1/cars/1` con datos válidos (`200`)
  - `09f_PUT_CAR_404` → `PUT /api/v1/cars/999` (`404`)
  - `09g_PUT_CAR_INVALID_400` → `PUT /api/v1/cars/1` con precio `<= 0` o año inválido (`400`)
  - `09h_PUT_CAR_DUPLICATE_409` → `PUT /api/v1/cars/1` con matrícula de otro coche (`409`)
- [x] **Endpoint 10 — Borrado de coche**:
  - `10_DELETE_CAR_204` → `DELETE /api/v1/cars/8` (`204`)
  - `10b_DELETE_CAR_404` → `DELETE /api/v1/cars/999` (`404`)
- [x] **Ampliación Stats (+0,50)**:
  - `11_GET_DEALERSHIP_STATS_200` → `GET /api/v1/dealerships/1/stats` (`200`)
  - `11b_GET_DEALERSHIP_STATS_404` → `GET /api/v1/dealerships/999/stats` (`404`)
- [x] Reiniciar la app y ejecutar **toda la colección en orden** para confirmar que cada petición devuelve el código de su nombre.

> **Commit sugerido:** `Completar colección Bruno con endpoints de coches y ampliaciones`

---

## Fase 5: `README.md`, verificación final y empaquetado

- [ ] Crear `README.md` en la raíz siguiendo exactamente la plantilla del apartado 10 del PDF:
  - Título y autor/a (`2º DAW · DWES · Proyecto 1`).
  - **Tema**: explicación breve de Concesionarios (`Dealership`) y Coches (`Car`).
  - **Cómo arrancarla**: `./mvnw spring-boot:run` / `.\mvnw.cmd spring-boot:run`.
  - **Tabla de Endpoints**: los 10 obligatorios + las 3 ampliaciones (`PUT /api/v1/cars/{id}`, filtros combinados en `GET /api/v1/cars`, `GET /api/v1/dealerships/{id}/stats`).
  - **Reglas de negocio**: todos los casos de `409` y `400`.
  - **Ampliaciones hechas**: listar las 3 ampliaciones (+1 punto).
  - **Decisiones**: notas útiles para la defensa (ej. concesionario 5 sin coches, validaciones de entrada en el servicio, uso de `AtomicLong` y `ConcurrentHashMap`).
- [ ] Comprobar el checklist del apartado 13 del PDF:
  - [ ] Arranca con `.\mvnw.cmd spring-boot:run` sin tocar nada.
  - [ ] Ningún controller tiene un repositorio en su constructor.
  - [ ] Ninguna respuesta devuelve un modelo directamente (solo `...Response`).
  - [ ] `git log --oneline` muestra al menos 5 commits descriptivos.
  - [ ] Todas las peticiones de Bruno pasan recién arrancada la API.
- [ ] *(Opcional)* Borrar este archivo `PLAN.md` antes del último commit/entrega para dejar la raíz limpia.
- [ ] Hacer el último commit: `Añadir README y revisar entrega final`.
- [ ] Ejecutar `.\mvnw.cmd clean` para borrar `target/`.
- [ ] Crear `P1_ApellidoNombre.zip` comprobando que:
  - **Incluye**: `src/`, `pom.xml`, `mvnw`, `mvnw.cmd`, `.mvn/`, `README.md`, `bruno/` y `.git/` (activar elementos ocultos en Windows).
  - **No incluye**: `target/`, `.idea/`, `.vscode/`, `logs/`.
- [ ] Descomprimir el ZIP en una carpeta temporal aparte y arrancar con `.\mvnw.cmd spring-boot:run` para verificar que funciona desde cero.
