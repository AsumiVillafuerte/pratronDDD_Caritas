package pe.edu.vallegrande.sigrc.specialties.infrastructure.adapter.input.web.dto.response;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class SpecialtyResponse {
    private String id;
    private String code;
    private String name;
    private String category;
    private String description;
    private BigDecimal budget;
    private BigDecimal spent;
    private String color;
    private String icon;
    private String status;
    private LocalDateTime updatedAt;
}
