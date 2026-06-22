package org.example.bookw.service;

import org.example.bookw.entity.Article;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.Optional;
import java.util.Set;

public interface ArticleService {

    Article create(Article article, Set<Long> tagIds);

    Article update(Article article, Set<Long> tagIds);

    Optional<Article> findById(Long id);

    Article publish(Long id);

    Article draft(Long id);

    Page<Article> findAll(Pageable pageable);

    Page<Article> findByStatus(Integer status, Pageable pageable);

    Page<Article> findByCategory(Long categoryId, Pageable pageable);

    Page<Article> findByUser(Long userId, Pageable pageable);

    Page<Article> search(String keyword, Pageable pageable);

    void deleteById(Long id);

    void incrementViewCount(Long id);
}
