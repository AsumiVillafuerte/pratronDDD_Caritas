package pe.edu.vallegrande.sigrc.specialties.domain.port.output;

import pe.edu.vallegrande.sigrc.specialties.domain.model.Specialty;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

/**
 * Puerto de salida que abstrae la persistencia de especialidades.
 *
 * La implementación concreta puede ser MongoDB, bases de datos relacionales u otros
 * mecanismos de almacenamiento sin afectar la lógica de negocio.
 */
public interface SpecialtyRepository {
    Flux<Specialty> findAll();
    Flux<Specialty> findByCategory(String category);
    Flux<Specialty> findByStatus(String status);
    Mono<Specialty> findById(String id);
    Mono<Specialty> save(Specialty specialty);
}
