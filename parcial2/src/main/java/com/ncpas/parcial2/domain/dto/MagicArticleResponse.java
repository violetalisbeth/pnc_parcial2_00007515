package com.ncpas.parcial2.domain.dto;

import com.ncpas.parcial2.domain.entities.MagicArticle;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.util.UUID;

@Getter
@Setter
@Builder
public class MagicArticleResponse {

    private UUID id;
    private String name;
    private String description;
    private BigDecimal price;
    private Boolean available;
    private MagicArticle category;
}