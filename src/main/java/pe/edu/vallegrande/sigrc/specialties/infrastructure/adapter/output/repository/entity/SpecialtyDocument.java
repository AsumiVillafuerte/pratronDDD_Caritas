package pe.edu.vallegrande.sigrc.specialties.infrastructure.adapter.output.repository.entity;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.Id;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.Field;
import org.springframework.data.mongodb.core.mapping.FieldType;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Documento de MongoDB que representa una especialidad.
 *
 * Esta clase es parte de la capa de infraestructura y no debe ser accesible desde
 * el dominio. Solo el mapper la conoce y la transforma a/desde la entidad de dominio.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Document(collection = "specialties")
public class SpecialtyDocument {
    @Id
    private String id;
    private String code;
    private String name;
    private String category;
    private String description;

    @Field(targetType = FieldType.DECIMAL128)
    private BigDecimal budget;
    @Field(targetType = FieldType.DECIMAL128)
    private BigDecimal spent;

    private String color;
    private String icon;
    private String status;

    @CreatedDate
    private LocalDateTime createdAt;
    @LastModifiedDate
    private LocalDateTime updatedAt;
}
