package com.ncpas.parcial2.repository;

import com.ncpas.parcial2.domain.entities.MagicArticle;
import org.springframework.data.jpa.repository.JpaRepository;

import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;

public interface MagicArticleRepository extends JpaRepository<MagicArticle, UUID> {
    boolean existsByNameIgnoreCase(String name);
    boolean existsByNameTypeIgnoreCase(String name, Enum type);
    List<MagicArticle> findByType(Enum type);
    List<MagicArticle>findByCategoryAndAvaible(String category);
    List<MagicArticle> findByProvider(String provider);
    List<MagicArticle> findByPriceLessThanEqual(BigDecimal price);
    List<MagicArticle> findByPriceGreaterThanEqual(BigDecimal price);

}
