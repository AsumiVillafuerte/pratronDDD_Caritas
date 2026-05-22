# VG MS Specialties

Microservicio de gestión de especialidades que aplica una arquitectura basada en Domain-Driven Design (DDD) y una canalización de calidad para detectar errores temprano.

## Estructura DDD

- `domain`: modelos de negocio, excepciones y puertos.
- `application`: implementación de los casos de uso.
- `infrastructure`: adaptadores de entrada HTTP, persistencia MongoDB y configuración.

## Cómo se organiza el código

- `Specialty`: entidad de dominio.
- `SpecialtyService`: puerto de entrada (use case) para operaciones sobre especialidades.
- `SpecialtyRepository`: puerto de salida para persistencia.
- `SpecialtyServiceImpl`: implementación de la lógica de negocio.
- `SpecialtyController`: adaptador REST.
- `SpecialtyPersistenceAdapter`: adaptador a MongoDB.

## Instrucciones de ejecución

1. Compilar y ejecutar pruebas:
   ```bash
   mvn clean verify
   ```

2. Ejecutar el servicio localmente:
   ```bash
   mvn spring-boot:run
   ```

3. Construir imagen Docker:
   ```bash
   docker build -t vg-ms-specialties .
   ```

4. Ejecutar la imagen:
   ```bash
   docker run -p 8087:8087 vg-ms-specialties
   ```

## Integración de calidad y seguridad

- `ARCHITECTURE.md`: documentación detallada de la implementación DDD.
- `sonar-project.properties`: configuración para análisis SonarQube.
- `.github/workflows/ci.yml`: pipeline de CI que construye, prueba, escanea y analiza.

### SonarQube

El análisis SonarQube se ejecuta cuando están definidos los secretos `SONAR_HOST_URL` y `SONAR_TOKEN` en un archivo `.env`.

### Trivy

La imagen Docker se escanea con Trivy para detectar vulnerabilidades `HIGH` y `CRITICAL`.
