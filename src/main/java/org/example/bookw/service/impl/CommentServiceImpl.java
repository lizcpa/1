package org.example.bookw.service.impl;

import lombok.RequiredArgsConstructor;
import org.example.bookw.entity.Comment;
import org.example.bookw.repository.CommentRepository;
import org.example.bookw.service.CommentService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CommentServiceImpl implements CommentService {

    private final CommentRepository commentRepository;

    @Override
    @Transactional
    public Comment create(Comment comment) {
        return commentRepository.save(comment);
    }

    @Override
    public Comment findById(Long id) {
        return commentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("评论不存在"));
    }

    @Override
    public List<Comment> findTopLevelByArticle(Long articleId) {
        return commentRepository.findByArticleIdAndParentIsNullOrderByCreateTimeDesc(articleId);
    }

    @Override
    public List<Comment> findAllByArticle(Long articleId) {
        return commentRepository.findByArticleIdOrderByCreateTimeDesc(articleId);
    }

    @Override
    public List<Comment> findReplies(Long parentId) {
        return commentRepository.findByParentIdOrderByCreateTimeAsc(parentId);
    }

    @Override
    @Transactional
    public void deleteById(Long id) {
        commentRepository.deleteById(id);
    }
}
