package pe.edu.vallegrande.sigrc.specialties.infrastructure.adapter.input.web.dto.request;

import java.math.BigDecimal;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class SpecialtyRequest {

    @NotBlank(message = "El código es obligatorio")
    @Size(max = 20, message = "El código no puede exceder 20 caracteres")
    private String code;

    @NotBlank(message = "El nombre es obligatorio")
    @Size(max = 100, message = "El nombre no puede exceder 100 caracteres")
    private String name;

    @NotBlank(message = "La categoría es obligatoria")
    @Size(max = 50, message = "La categoría no puede exceder 50 caracteres")
    private String category;

    @Size(max = 500, message = "La descripción no puede exceder 500 caracteres")
    private String description;

    @NotNull(message = "El presupuesto es obligatorio")
    @DecimalMin(value = "0.0", inclusive = true, message = "El presupuesto debe ser mayor o igual a 0")
    private BigDecimal budget;

    @Size(max = 20, message = "El color no puede exceder 20 caracteres")
    private String color;

    @Size(max = 200, message = "El icono no puede exceder 200 caracteres")
    private String icon;
}
