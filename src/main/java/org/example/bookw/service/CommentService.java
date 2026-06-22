package org.example.bookw.service;

import org.example.bookw.entity.Comment;

import java.util.List;

public interface CommentService {

    Comment create(Comment comment);

    Comment findById(Long id);

    List<Comment> findTopLevelByArticle(Long articleId);

    List<Comment> findAllByArticle(Long articleId);

    List<Comment> findReplies(Long parentId);

    void deleteById(Long id);
}
