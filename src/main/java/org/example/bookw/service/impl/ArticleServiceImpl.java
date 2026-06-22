package org.example.bookw.service.impl;

import lombok.RequiredArgsConstructor;
import org.example.bookw.entity.Article;
import org.example.bookw.entity.Tag;
import org.example.bookw.repository.ArticleRepository;
import org.example.bookw.repository.TagRepository;
import org.example.bookw.service.ArticleService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Optional;
import java.util.Set;

@Service
@RequiredArgsConstructor
public class ArticleServiceImpl implements ArticleService {

    private final ArticleRepository articleRepository;
    private final TagRepository tagRepository;

    @Override
    @Transactional
    public Article create(Article article, Set<Long> tagIds) {
        if (tagIds != null && !tagIds.isEmpty()) {
            Set<Tag> tags = new HashSet<>(tagRepository.findAllById(tagIds));
            article.setTags(tags);
        }
        return articleRepository.save(article);
    }

    @Override
    @Transactional
    public Article update(Article article, Set<Long> tagIds) {
        Article existing = articleRepository.findById(article.getId())
                .orElseThrow(() -> new RuntimeException("文章不存在"));

        if (article.getTitle() != null) {
            existing.setTitle(article.getTitle());
        }
        if (article.getContent() != null) {
            existing.setContent(article.getContent());
        }
        if (article.getSummary() != null) {
            existing.setSummary(article.getSummary());
        }
        if (article.getCoverImage() != null) {
            existing.setCoverImage(article.getCoverImage());
        }
        if (article.getCategory() != null) {
            existing.setCategory(article.getCategory());
        }
        if (tagIds != null) {
            Set<Tag> tags = new HashSet<>(tagRepository.findAllById(tagIds));
            existing.setTags(tags);
        }
        return articleRepository.save(existing);
    }

    @Override
    public Optional<Article> findById(Long id) {
        return articleRepository.findById(id);
    }

    @Override
    @Transactional
    public Article publish(Long id) {
        Article article = articleRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("文章不存在"));
        article.setStatus(1);
        article.setPublishTime(LocalDateTime.now());
        return articleRepository.save(article);
    }

    @Override
    @Transactional
    public Article draft(Long id) {
        Article article = articleRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("文章不存在"));
        article.setStatus(0);
        return articleRepository.save(article);
    }

    @Override
    public Page<Article> findAll(Pageable pageable) {
        return articleRepository.findAll(pageable);
    }

    @Override
    public Page<Article> findByStatus(Integer status, Pageable pageable) {
        return articleRepository.findByStatus(status, pageable);
    }

    @Override
    public Page<Article> findByCategory(Long categoryId, Pageable pageable) {
        return articleRepository.findByCategoryId(categoryId, pageable);
    }

    @Override
    public Page<Article> findByUser(Long userId, Pageable pageable) {
        return articleRepository.findByUserId(userId, pageable);
    }

    @Override
    public Page<Article> search(String keyword, Pageable pageable) {
        return articleRepository.searchPublished(keyword, pageable);
    }

    @Override
    @Transactional
    public void deleteById(Long id) {
        articleRepository.deleteById(id);
    }

    @Override
    @Transactional
    public void incrementViewCount(Long id) {
        articleRepository.incrementViewCount(id);
    }
}
