package com.ncpas.parcial2.domain.dto;

import com.ncpas.parcial2.domain.entities.MagicArticle;
import jakarta.validation.constraints.*;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
public class MagicArticleRequest {

    @NotBlank(message = "Se requiere el nombre del artículo")
    private String name;

    private String description;

    @NotNull(message = "El precio es obligatorio")
    @DecimalMin(value = "0.01", message = "El precio debe ser mayor a 0")
    private BigDecimal price;

    @NotNull(message = "La cantidad es obligatoria")
    @Min(value = 0, message = "La cantidad no puede ser negativa")
    private Integer quantity;

    private Boolean available;

    @NotNull(message = "La categoría es obligatoria")
    private MagicArticle category;
}