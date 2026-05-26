package com.ncpas.parcial2.domain.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.util.UUID;
@Entity
@Table(name = "magic_articles")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class MagicArticle {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(nullable = false, unique = true)
    private String name;

    @Column(name = "type")
    private Enum type;

    @Column(nullable = false)
    private BigDecimal price;

    @Column(name ="MagicProvider")
    private String provider;

}
