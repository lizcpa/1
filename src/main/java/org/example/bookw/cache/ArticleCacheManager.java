package org.example.bookw.cache;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.example.bookw.entity.Article;
import org.example.bookw.repository.ArticleRepository;
import org.example.bookw.service.RedisService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.concurrent.TimeUnit;

@Slf4j
@Component
@RequiredArgsConstructor
public class ArticleCacheManager {

    private final RedisService redisService;
    private final ArticleRepository articleRepository;

    private static final String HOT_ARTICLES_KEY = "hot:articles";
    private static final long CACHE_TTL_HOURS = 2;

    @SuppressWarnings("unchecked")
    public Page<Article> getHotArticles(Pageable pageable) {
        String key = HOT_ARTICLES_KEY + ":" + pageable.getPageNumber() + ":" + pageable.getPageSize();
        try {
            Object cached = redisService.get(key);
            if (cached != null) {
                log.debug("缓存命中: {}", key);
                return (Page<Article>) cached;
            }
        } catch (Exception e) {
            log.warn("缓存读取失败: {}", e.getMessage());
        }

        Page<Article> articles = articleRepository.findByStatus(1, pageable);
        try {
            redisService.set(key, articles, CACHE_TTL_HOURS, TimeUnit.HOURS);
        } catch (Exception e) {
            log.warn("缓存写入失败: {}", e.getMessage());
        }
        return articles;
    }

    public void evictHotArticles() {
        try {
            redisService.delete(HOT_ARTICLES_KEY);
        } catch (Exception e) {
            log.warn("缓存清除失败: {}", e.getMessage());
        }
    }
}
