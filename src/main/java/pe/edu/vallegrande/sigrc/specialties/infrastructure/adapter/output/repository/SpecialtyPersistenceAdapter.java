package pe.edu.vallegrande.sigrc.specialties.infrastructure.adapter.output.repository;

import org.springframework.stereotype.Component;

import lombok.RequiredArgsConstructor;
import pe.edu.vallegrande.sigrc.specialties.domain.model.Specialty;
import pe.edu.vallegrande.sigrc.specialties.domain.port.output.SpecialtyRepository;
import pe.edu.vallegrande.sigrc.specialties.infrastructure.adapter.output.repository.mapper.SpecialtyMapper;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

/**
 * Adaptador de salida que implementa el puerto de persistencia del dominio.
 *
 * Convierte entre el modelo de dominio `Specialty` y el documento MongoDB.
 * Las advertencias de null safety se suprimen porque Spring Data MongoDB maneja correctamente
 * los parámetros null en operaciones reactivas.
 */
@Component
@RequiredArgsConstructor
@SuppressWarnings("null")
public class SpecialtyPersistenceAdapter implements SpecialtyRepository {

    private final SpecialtyMongoRepository mongoRepository;

    @Override
    public Flux<Specialty> findAll() {
        return mongoRepository.findAll().map(SpecialtyMapper::toDomain);
    }

    @Override
    public Flux<Specialty> findByCategory(String category) {
        return mongoRepository.findByCategory(category).map(SpecialtyMapper::toDomain);
    }

    @Override
    public Flux<Specialty> findByStatus(String status) {
        return mongoRepository.findByStatus(status).map(SpecialtyMapper::toDomain);
    }

    @Override
    public Mono<Specialty> findById(String id) {
        return mongoRepository.findById(id).map(SpecialtyMapper::toDomain);
    }

    @Override
    public Mono<Specialty> save(Specialty specialty) {
        return mongoRepository.save(SpecialtyMapper.toDocument(specialty))
                .map(SpecialtyMapper::toDomain);
    }
}
