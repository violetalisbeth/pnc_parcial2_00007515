package com.ncpas.parcial2.service;

import com.ncpas.parcial2.domain.entities.MagicArticle;
import com.ncpas.parcial2.repository.MagicArticleRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;


public interface MagicArticleService {

    private final MagicArticleRepository magicArticleRepository;

    @Override
    public void createMagicArticle(MagicArticle magic) {
        magicArticleRepository.save(magic);
    }
    @Override
    public List<MagicArticle> getAllMagicArticles() {
        return magicArticleRepository.findAll();
    }
    @Override
    public MagicArticle getMagicArticleById(UUID id) {
        return magicArticleRepository.findById(id).orElseThrow();
    }
    @Override
    public void updateMagicArticle(UUID id, MagicArticle magic) {
        MagicArticle existingMagicArticle = magicArticleRepository.findById(id).orElseThrow();
        existingMagicArticle.setName(magic.getName());
        existingMagicArticle.setType(magic.getType());
        magicArticleRepository.save(existingMagicArticle);
    }
    @Override
    public MagicArticle deleteMagicArticle(UUID id) {
        MagicArticle existingMagicArticle = magicArticleRepository.findById(id).orElseThrow();
        magicArticleRepository.delete(existingMagicArticle);
        return existingMagicArticle;
    }
}
