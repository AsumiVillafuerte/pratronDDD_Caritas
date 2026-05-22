package pe.edu.vallegrande.sigrc.specialties.infrastructure.adapter.output.repository.mapper;

import pe.edu.vallegrande.sigrc.specialties.domain.model.Specialty;
import pe.edu.vallegrande.sigrc.specialties.domain.model.SpecialtyStatus;
import pe.edu.vallegrande.sigrc.specialties.infrastructure.adapter.output.repository.entity.SpecialtyDocument;

/**
 * Mapper que transforma entre la entidad de dominio y el documento de persistencia.
 *
 * Mantiene la separación entre el dominio (Specialty) y los detalles de infraestructura
 * (SpecialtyDocument). Solo el adaptador de persistencia debe usar este mapper.
 */
public class SpecialtyMapper {

    /**
     * Constructor privado para evitar instanciación de clase utilidad.
     */
    private SpecialtyMapper() {
        throw new IllegalStateException("Clase utilidad no puede ser instanciada");
    }

    /**
     * Convierte un documento MongoDB a una entidad de dominio.
     *
     * @param doc el documento de persistencia
     * @return la entidad de dominio
     */
    public static Specialty toDomain(SpecialtyDocument doc) {
        return Specialty.builder()
                .id(doc.getId())
                .code(doc.getCode())
                .name(doc.getName())
                .category(doc.getCategory())
                .description(doc.getDescription())
                .budget(doc.getBudget())
                .spent(doc.getSpent())
                .color(doc.getColor())
                .icon(doc.getIcon())
                .status(doc.getStatus() != null ? SpecialtyStatus.valueOf(doc.getStatus()) : null)
                .createdAt(doc.getCreatedAt())
                .updatedAt(doc.getUpdatedAt())
                .build();
    }

    /**
     * Convierte una entidad de dominio a un documento MongoDB.
     *
     * @param domain la entidad de dominio
     * @return el documento de persistencia
     */
    public static SpecialtyDocument toDocument(Specialty domain) {
        return SpecialtyDocument.builder()
                .id(domain.getId())
                .code(domain.getCode())
                .name(domain.getName())
                .category(domain.getCategory())
                .description(domain.getDescription())
                .budget(domain.getBudget())
                .spent(domain.getSpent())
                .color(domain.getColor())
                .icon(domain.getIcon())
                .status(domain.getStatus() != null ? domain.getStatus().name() : SpecialtyStatus.ACTIVE.name())
                .createdAt(domain.getCreatedAt())
                .updatedAt(domain.getUpdatedAt())
                .build();
    }
}
