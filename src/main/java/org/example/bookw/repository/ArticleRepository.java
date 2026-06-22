package org.example.bookw.repository;

import org.example.bookw.entity.Article;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface ArticleRepository extends JpaRepository<Article, Long> {

    Page<Article> findByStatus(Integer status, Pageable pageable);

    Page<Article> findByCategoryId(Long categoryId, Pageable pageable);

    Page<Article> findByUserId(Long userId, Pageable pageable);

    Page<Article> findByTitleContaining(String keyword, Pageable pageable);

    @Query("SELECT a FROM Article a WHERE a.status = 1 AND a.title LIKE %:keyword%")
    Page<Article> searchPublished(@Param("keyword") String keyword, Pageable pageable);

    @Modifying
    @Query("UPDATE Article a SET a.viewCount = a.viewCount + 1 WHERE a.id = :id")
    void incrementViewCount(@Param("id") Long id);
}
