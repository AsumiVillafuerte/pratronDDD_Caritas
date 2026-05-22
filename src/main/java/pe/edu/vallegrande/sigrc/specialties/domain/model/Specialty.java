package pe.edu.vallegrande.sigrc.specialties.domain.model;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import lombok.Builder;
import lombok.Getter;

/**
 * Entidad de dominio que representa una especialidad médica.
 *
 * Esta clase forma parte del modelo de dominio DDD y contiene la información
 * y las operaciones de la agregación de especialidad.
 */
@Getter
@Builder
public class Specialty {
    private String id;
    private String code;
    private String name;
    private String category;
    private String description;
    private BigDecimal budget;
    private BigDecimal spent;
    private String color;
    private String icon;
    private SpecialtyStatus status;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    /**
     * Marca la especialidad como inactiva y actualiza la fecha de modificación.
     */
    public void disable() {
        this.status = SpecialtyStatus.INACTIVE;
        this.updatedAt = LocalDateTime.now();
    }

    /**
     * Actualiza los campos modificables de la especialidad.
     *
     * @param name        nuevo nombre de la especialidad
     * @param category    nueva categoría de la especialidad
     * @param description nueva descripción de la especialidad
     */
    public void updateInfo(String name, String category, String description) {
        this.name = name;
        this.category = category;
        this.description = description;
        this.updatedAt = LocalDateTime.now();
    }
}
