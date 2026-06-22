package org.example.bookw.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.example.bookw.common.Result;
import org.example.bookw.dto.CommentRequest;
import org.example.bookw.entity.Comment;
import org.example.bookw.entity.User;
import org.example.bookw.service.CommentService;
import org.example.bookw.service.UserService;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Tag(name = "评论管理")
@RestController
@RequestMapping("/api/comments")
@RequiredArgsConstructor
public class CommentController {

    private final CommentService commentService;
    private final UserService userService;

    @Operation(summary = "查询文章顶级评论")
    @GetMapping("/article/{articleId}")
    public Result<List<Comment>> listByArticle(@PathVariable Long articleId) {
        return Result.success(commentService.findTopLevelByArticle(articleId));
    }

    @Operation(summary = "查询评论的回复")
    @GetMapping("/{parentId}/replies")
    public Result<List<Comment>> listReplies(@PathVariable Long parentId) {
        return Result.success(commentService.findReplies(parentId));
    }

    @Operation(summary = "发表评论")
    @PostMapping
    @PreAuthorize("isAuthenticated()")
    public Result<Comment> create(@Valid @RequestBody CommentRequest request,
                                  @AuthenticationPrincipal User currentUser) {
        Comment comment = new Comment();
        comment.setContent(request.getContent());

        org.example.bookw.entity.Article article = new org.example.bookw.entity.Article();
        article.setId(request.getArticleId());
        comment.setArticle(article);

        comment.setUser(currentUser);

        if (request.getParentId() != null) {
            Comment parent = new Comment();
            parent.setId(request.getParentId());
            comment.setParent(parent);
        }

        return Result.success(commentService.create(comment));
    }

    @Operation(summary = "删除评论")
    @DeleteMapping("/{id}")
    @PreAuthorize("isAuthenticated()")
    public Result<Void> delete(@PathVariable Long id, @AuthenticationPrincipal User currentUser) {
        Comment comment = commentService.findById(id);
        if (!comment.getUser().getId().equals(currentUser.getId()) &&
                !currentUser.getRole().equals("ADMIN")) {
            return Result.error(403, "无权删除此评论");
        }
        commentService.deleteById(id);
        return Result.success();
    }
}
