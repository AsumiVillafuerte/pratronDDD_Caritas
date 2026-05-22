package pe.edu.vallegrande.sigrc.specialties.domain.port.input;

import pe.edu.vallegrande.sigrc.specialties.domain.model.Specialty;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

/**
 * Puerto de entrada que define los casos de uso disponibles para especialidades.
 *
 * Esta interfaz pertenece a la capa de aplicación y mantiene al dominio independiente
 * de los adaptadores externos.
 */
public interface SpecialtyService {
    Flux<Specialty> findAll();
    Flux<Specialty> findActive();
    Flux<Specialty> findByCategory(String category);
    Mono<Specialty> findById(String id);
    Mono<Specialty> create(Specialty specialty);
    Mono<Specialty> update(String id, Specialty specialty);
    Mono<Specialty> disable(String id);
}
