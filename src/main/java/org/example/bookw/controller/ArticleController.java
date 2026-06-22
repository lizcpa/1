package org.example.bookw.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.example.bookw.common.Result;
import org.example.bookw.entity.Article;
import org.example.bookw.entity.Category;
import org.example.bookw.entity.Tag;
import org.example.bookw.service.ArticleService;
import org.example.bookw.service.CategoryService;
import org.example.bookw.service.TagService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Tag(name = "文章管理")
@RestController
@RequestMapping("/api/articles")
@RequiredArgsConstructor
public class ArticleController {

    private final ArticleService articleService;
    private final CategoryService categoryService;
    private final TagService tagService;

    @Operation(summary = "分页查询文章列表")
    @GetMapping
    public Result<Page<Article>> list(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(required = false) Integer status,
            @RequestParam(required = false) Long categoryId,
            @RequestParam(required = false) Long userId,
            @RequestParam(required = false) String keyword) {
        PageRequest pageRequest = PageRequest.of(page, size, Sort.by(Sort.Direction.DESC, "createTime"));
        Page<Article> result;
        if (keyword != null && !keyword.isBlank()) {
            result = articleService.search(keyword, pageRequest);
        } else if (status != null) {
            result = articleService.findByStatus(status, pageRequest);
        } else if (categoryId != null) {
            result = articleService.findByCategory(categoryId, pageRequest);
        } else if (userId != null) {
            result = articleService.findByUser(userId, pageRequest);
        } else {
            result = articleService.findAll(pageRequest);
        }
        return Result.success(result);
    }

    @Operation(summary = "查询文章详情")
    @GetMapping("/{id}")
    public Result<Article> detail(@PathVariable Long id) {
        articleService.incrementViewCount(id);
        return Result.success(articleService.findById(id).orElseThrow(() -> new RuntimeException("文章不存在")));
    }

    @Operation(summary = "发布文章")
    @PostMapping
    @PreAuthorize("isAuthenticated()")
    public Result<Article> create(@RequestBody org.example.bookw.dto.ArticleRequest request) {
        Article article = new Article();
        article.setTitle(request.getTitle());
        article.setContent(request.getContent());
        article.setSummary(request.getSummary());
        article.setCoverImage(request.getCoverImage());
        if (request.getCategoryId() != null) {
            Category category = categoryService.findById(request.getCategoryId())
                    .orElseThrow(() -> new RuntimeException("分类不存在"));
            article.setCategory(category);
        }
        return Result.success(articleService.create(article, request.getTagIds()));
    }

    @Operation(summary = "更新文章")
    @PutMapping("/{id}")
    @PreAuthorize("isAuthenticated()")
    public Result<Article> update(@PathVariable Long id, @RequestBody org.example.bookw.dto.ArticleRequest request) {
        Article article = new Article();
        article.setId(id);
        article.setTitle(request.getTitle());
        article.setContent(request.getContent());
        article.setSummary(request.getSummary());
        article.setCoverImage(request.getCoverImage());
        if (request.getCategoryId() != null) {
            Category category = categoryService.findById(request.getCategoryId())
                    .orElseThrow(() -> new RuntimeException("分类不存在"));
            article.setCategory(category);
        }
        return Result.success(articleService.update(article, request.getTagIds()));
    }

    @Operation(summary = "发布文章（状态变更）")
    @PutMapping("/{id}/publish")
    @PreAuthorize("isAuthenticated()")
    public Result<Article> publish(@PathVariable Long id) {
        return Result.success(articleService.publish(id));
    }

    @Operation(summary = "转为草稿")
    @PutMapping("/{id}/draft")
    @PreAuthorize("isAuthenticated()")
    public Result<Article> draft(@PathVariable Long id) {
        return Result.success(articleService.draft(id));
    }

    @Operation(summary = "删除文章")
    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public Result<Void> delete(@PathVariable Long id) {
        articleService.deleteById(id);
        return Result.success();
    }

    // ========== 分类接口 ==========

    @Operation(summary = "查询所有分类")
    @GetMapping("/categories")
    public Result<List<Category>> listCategories() {
        return Result.success(categoryService.findAll());
    }

    @Operation(summary = "创建分类")
    @PostMapping("/categories")
    @PreAuthorize("hasRole('ADMIN')")
    public Result<Category> createCategory(@RequestBody Category category) {
        return Result.success(categoryService.create(category));
    }

    @Operation(summary = "更新分类")
    @PutMapping("/categories/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public Result<Category> updateCategory(@PathVariable Long id, @RequestBody Category category) {
        category.setId(id);
        return Result.success(categoryService.update(category));
    }

    @Operation(summary = "删除分类")
    @DeleteMapping("/categories/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public Result<Void> deleteCategory(@PathVariable Long id) {
        categoryService.deleteById(id);
        return Result.success();
    }

    // ========== 标签接口 ==========

    @Operation(summary = "查询所有标签")
    @GetMapping("/tags")
    public Result<List<Tag>> listTags() {
        return Result.success(tagService.findAll());
    }

    @Operation(summary = "创建标签")
    @PostMapping("/tags")
    @PreAuthorize("hasRole('ADMIN')")
    public Result<Tag> createTag(@RequestBody Tag tag) {
        return Result.success(tagService.create(tag));
    }

    @Operation(summary = "更新标签")
    @PutMapping("/tags/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public Result<Tag> updateTag(@PathVariable Long id, @RequestBody Tag tag) {
        tag.setId(id);
        return Result.success(tagService.update(tag));
    }

    @Operation(summary = "删除标签")
    @DeleteMapping("/tags/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public Result<Void> deleteTag(@PathVariable Long id) {
        tagService.deleteById(id);
        return Result.success();
    }
}
