package pe.edu.vallegrande.sigrc.specialties.infrastructure.adapter.output.repository;

import org.springframework.data.mongodb.repository.ReactiveMongoRepository;
import org.springframework.stereotype.Repository;

import pe.edu.vallegrande.sigrc.specialties.infrastructure.adapter.output.repository.entity.SpecialtyDocument;
import reactor.core.publisher.Flux;

/**
 * Repositorio reactivo para acceso a datos de especialidades en MongoDB.
 *
 * Esta interfaz extiende ReactiveMongoRepository proporcionando métodos no bloqueantes
 * para operaciones CRUD. Se implementa mediante Spring Data MongoDB.
 */
@Repository
public interface SpecialtyMongoRepository extends ReactiveMongoRepository<SpecialtyDocument, String> {
    /**
     * Busca todas las especialidades por categoría.
     *
     * @param category la categoría a buscar
     * @return flujo reactivo de documentos de especialidad
     */
    Flux<SpecialtyDocument> findByCategory(String category);

    /**
     * Busca todas las especialidades por estado.
     *
     * @param status el estado a buscar
     * @return flujo reactivo de documentos de especialidad
     */
    Flux<SpecialtyDocument> findByStatus(String status);
}
