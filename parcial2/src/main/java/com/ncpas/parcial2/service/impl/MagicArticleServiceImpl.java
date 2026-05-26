package com.ncpas.parcial2.service.impl;


import com.ncpas.parcial2.domain.entities.MagicArticle;
import com.ncpas.parcial2.service.MagicArticleService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class MagicArticleServiceImpl implements MagicArticleService {
private final MagicArticleService magicArticleService;

    @Override
    public void createMagicArticle(MagicArticle magic) {
        magicArticleService.createMagicArticle(magic);
    }

    @Override
    public List<MagicArticle> getAllMagicArticles() {
        return magicArticleService.getAllMagicArticles();
    }

    @Override
    public MagicArticle getMagicArticleById(UUID id) {
        return magicArticleService.getMagicArticleById(id);
    }

    @Override
    public void updateMagicArticle(UUID id, MagicArticle magic) {
        magicArticleService.updateMagicArticle(id, magic);
    }

    @Override
    public MagicArticle deleteMagicArticle(UUID id) {
        return magicArticleService.deleteMagicArticle(id);
    }
}
