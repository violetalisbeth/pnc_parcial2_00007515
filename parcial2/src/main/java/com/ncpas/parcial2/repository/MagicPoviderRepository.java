package com.ncpas.parcial2.repository;

import com.ncpas.parcial2.domain.entities.MagicArticle;
import com.ncpas.parcial2.domain.entities.MagicProvider;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface MagicPoviderRepository extends JpaRepository<MagicArticle, UUID> {
boolean existsByNameIgnoreCase(String name);
boolean existsByNameTypeIgnoreCase(String name, Enum type);
List<MagicArticle> findByType(Enum type);
List<MagicProvider> findAvailableProvidersByType(Enum type);
List<MagicProvider> findByCategoryAndAvaible(String category);
}
