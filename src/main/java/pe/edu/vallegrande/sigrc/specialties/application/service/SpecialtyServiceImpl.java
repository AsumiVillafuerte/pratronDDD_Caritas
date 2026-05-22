package pe.edu.vallegrande.sigrc.specialties.application.service;

import lombok.RequiredArgsConstructor;
import pe.edu.vallegrande.sigrc.specialties.domain.exception.NotFoundException;
import pe.edu.vallegrande.sigrc.specialties.domain.model.Specialty;
import pe.edu.vallegrande.sigrc.specialties.domain.model.SpecialtyStatus;
import pe.edu.vallegrande.sigrc.specialties.domain.port.input.SpecialtyService;
import pe.edu.vallegrande.sigrc.specialties.domain.port.output.SpecialtyRepository;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

/**
 * Implementación de los casos de uso de especialidades.
 *
 * La capa de aplicación usa puertos para comunicarse con la infraestructura sin depender
 * de detalles concretos de persistencia.
 */
@RequiredArgsConstructor
public class SpecialtyServiceImpl implements SpecialtyService {

    private final SpecialtyRepository repository;

    @Override
    public Flux<Specialty> findAll() {
        return repository.findAll();
    }

    @Override
    public Flux<Specialty> findActive() {
        return repository.findByStatus(SpecialtyStatus.ACTIVE.name());
    }

    @Override
    public Flux<Specialty> findByCategory(String category) {
        return repository.findByCategory(category);
    }

    @Override
    public Mono<Specialty> findById(String id) {
        return repository.findById(id);
    }

    @Override
    public Mono<Specialty> create(Specialty specialty) {
        return repository.save(specialty);
    }

    @Override
    public Mono<Specialty> update(String id, Specialty updatedData) {
        return repository.findById(id)
                .switchIfEmpty(Mono.error(new NotFoundException("Especialidad no encontrada con ID: " + id)))
                .flatMap(existing -> {
                    existing.updateInfo(updatedData.getName(), updatedData.getCategory(), updatedData.getDescription());
                    return repository.save(existing);
                });
    }

    @Override
    public Mono<Specialty> disable(String id) {
        return repository.findById(id)
                .switchIfEmpty(Mono.error(new NotFoundException("Especialidad no encontrada con ID: " + id)))
                .flatMap(existing -> {
                    existing.disable();
                    return repository.save(existing);
                });
    }
}
