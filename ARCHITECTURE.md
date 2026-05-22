# Arquitectura DDD del microservicio `vg-ms-specialties`

Este proyecto sigue una implementación de Domain-Driven Design (DDD) con capas claramente separadas:

- `domain`: modelo de negocio y puertos (interfaces) que definen las reglas de negocio.
- `application`: casos de uso que implementan la lógica de la aplicación.
- `infrastructure`: adaptadores de entrada/salida, base de datos y configuración.

## Capas principales

### 1. Dominio (`src/main/java/pe/edu/vallegrande/sigrc/specialties/domain`)

- `model`: contiene la entidad `Specialty` y el valor `SpecialtyStatus`.
- `exception`: define excepciones del dominio como `NotFoundException`.
- `port/input`: define el puerto de entrada `SpecialtyService`, que es la API de casos de uso.
- `port/output`: define el puerto de salida `SpecialtyRepository`, que abstrae la persistencia.

### 2. Aplicación (`src/main/java/pe/edu/vallegrande/sigrc/specialties/application`)

- `service/SpecialtyServiceImpl`: implementa la lógica de los casos de uso usando solo el puerto de salida.

### 3. Infraestructura (`src/main/java/pe/edu/vallegrande/sigrc/specialties/infrastructure`)

#### 3.1. Adaptador de entrada HTTP
- `adapter/input/web/SpecialtyController`: maneja peticiones REST.
- `adapter/input/web/GlobalExceptionHandler`: centraliza el manejo de errores.
- `adapter/input/web/dto/request`: DTOs de entrada con validación.
- `adapter/input/web/dto/response`: DTOs de salida.
- `adapter/input/web/dto/common`: DTOs compartidos (respuestas y errores).

#### 3.2. Adaptador de salida MongoDB (persistencia)
- `adapter/output/repository/SpecialtyPersistenceAdapter`: implementa el puerto `SpecialtyRepository` del dominio.
- `adapter/output/repository/SpecialtyMongoRepository`: interfaz Reactiva que extiende `ReactiveMongoRepository`.
- `adapter/output/repository/entity/SpecialtyDocument`: documento MongoDB (solo debe usarse aquí).
- `adapter/output/repository/mapper/SpecialtyMapper`: transforma entre `Specialty` (dominio) y `SpecialtyDocument` (persistencia).

#### 3.3. Configuración
- `config/SpecialtyConfig`: bean configuration que resuelve dependencias e inyecta el adaptador en el servicio.

## Flujo de ejecución

1. El controlador `SpecialtyController` recibe la petición HTTP.
2. Valida la petición contra `SpecialtyRequest` (anotaciones @Valid).
3. Convierte `SpecialtyRequest` a la entidad de dominio `Specialty`.
4. Invoca el caso de uso en `SpecialtyService`.
5. El servicio usa el puerto `SpecialtyRepository` para acceder a datos.
6. La implementación `SpecialtyPersistenceAdapter` traduce el request a una consulta MongoDB.
7. `SpecialtyMongoRepository` ejecuta la operación en MongoDB de forma reactiva.
8. Los datos se mapean automáticamente entre `SpecialtyDocument` (persistencia) y `Specialty` (dominio).
9. La respuesta retorna como `Mono` o `Flux` reactivos.

## Estructura de carpetas y responsabilidades

```
src/main/java/pe/edu/vallegrande/sigrc/specialties/
│
├── domain/                          # Capa de dominio (independiente de infraestructura)
│   ├── model/Specialty.java         # Entidad de negocio
│   ├── model/SpecialtyStatus.java   # Enumeración de estado
│   ├── exception/                   # Excepciones del dominio
│   │   ├── DomainException.java
│   │   └── NotFoundException.java
│   └── port/                        # Puertos que el dominio expone
│       ├── input/SpecialtyService.java      # Puerto de entrada (casos de uso)
│       └── output/SpecialtyRepository.java  # Puerto de salida (persistencia)
│
├── application/                     # Capa de aplicación (lógica de casos de uso)
│   └── service/SpecialtyServiceImpl.java     # Implementación de los casos de uso
│
└── infrastructure/                  # Capa de infraestructura (detalles técnicos)
    ├── adapter/
    │   ├── input/
    │   │   └── web/
    │   │       ├── SpecialtyController.java         # REST controller
    │   │       ├── GlobalExceptionHandler.java      # Manejo centralizado de errores
    │   │       └── dto/
    │   │           ├── request/
    │   │           │   ├── SpecialtyRequest.java        # DTO para crear especialidad
    │   │           │   └── SpecialtyUpdateRequest.java  # DTO para actualizar
    │   │           ├── response/SpecialtyResponse.java  # DTO de respuesta
    │   │           └── common/
    │   │               ├── ApiResponse.java
    │   │               └── ErrorResponse.java
    │   └── output/
    │       └── repository/
    │           ├── SpecialtyMongoRepository.java           # Interfaz Reactive Spring Data
    │           ├── SpecialtyPersistenceAdapter.java        # Implementa puerto de salida
    │           ├── entity/
    │           │   └── SpecialtyDocument.java              # Documento MongoDB (mapeo ORM)
    │           └── mapper/
    │               └── SpecialtyMapper.java                # Transforma Specialty ↔ SpecialtyDocument
    │
    └── config/
        └── SpecialtyConfig.java     # Configuración de beans y inyección de dependencias
```


## Ventajas del diseño DDD aplicado

- Desacoplamiento entre dominio y persistencia.
- Claridad en responsabilidades de cada capa.
- Fácil de probar la lógica de negocio sin depender de la base de datos.
- Adaptadores reutilizables si se cambia la base de datos o la API.

## Reglas clave de la arquitectura

### ✅ Lo que SÍ debe ocurrir

- El **dominio** no importa nada de infraestructura.
- El **adaptador de entrada** (`SpecialtyController`) transforma DTOs a entidades de dominio.
- El **adaptador de salida** (`SpecialtyPersistenceAdapter`) traduce la entidad de dominio a documento de persistencia.
- El **mapper** es el único punto de transformación entre dominio y persistencia.
- Los casos de uso se implementan en **aplicación** y usan puertos.

### ❌ Lo que NO debe ocurrir

- **No importar `SpecialtyDocument` desde la capa de aplicación o dominio.**
- **No duplicar repositorios o documentos en múltiples paquetes.** (Se eliminaron los duplicados de `mongo/`)
- **No mezclar lógica de negocio con detalles de infraestructura.**
- **No usar directamente Spring Data annotations fuera de `repository/entity/`.**
- **No crear mappers en el controlador.** El mapper debe estar en infraestructura.

## Mantenimiento de la arquitectura limpia

## Documentación y calidad de código

- `README.md`: guía de uso, ejecución y escaneo.
- `sonar-project.properties`: configuración para análisis SonarQube.
- `.github/workflows/ci.yml`: pipeline que construye, prueba y escanea el código.

## Seguridad y calidad

- Trivy escanea la imagen Docker para vulnerabilidades críticas y altas.
- SonarQube revisa la calidad del código, cobertura y errores estáticos.

## Ejecución local

1. Compilar y ejecutar tests:
   ```bash
   mvn clean verify
   ```

2. Ejecutar la aplicación localmente:
   ```bash
   mvn spring-boot:run
   ```

3. Construir imagen Docker:
   ```bash
   docker build -t vg-ms-specialties .
   ```

4. Ejecutar imagen Docker:
   ```bash
   docker run -p 8087:8087 vg-ms-specialties
   ```

5. Escanear imagen con Trivy:
   ```bash
   trivy image --severity UNKNOWN,LOW,MEDIUM,HIGH,CRITICAL vg-ms-specialties:latest
   ```

## Checklist de revisión antes de hacer commits

- [ ] El dominio no importa clases de infraestructura.
- [ ] El `SpecialtyServiceImpl` solo usa interfaces de puertos, no implementaciones concretas.
- [ ] El `SpecialtyMongoRepository` es la única interfaz que extiende `ReactiveMongoRepository`.
- [ ] `SpecialtyDocument` existe en un solo lugar: `adapter/output/repository/entity/`.
- [ ] El `SpecialtyMapper` es el único punto que mapea entre `Specialty` y `SpecialtyDocument`.
- [ ] Los DTOs de entrada (`SpecialtyRequest`, `SpecialtyUpdateRequest`) tienen validaciones con `@Valid`.
- [ ] No hay duplicación de código entre capas.
- [ ] Los commentarios JavaDoc en las interfaces son claros sobre responsabilidades.

