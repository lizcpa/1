package org.example.bookw.repository;

import org.example.bookw.entity.Comment;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CommentRepository extends JpaRepository<Comment, Long> {

    List<Comment> findByArticleIdAndParentIsNullOrderByCreateTimeDesc(Long articleId);

    List<Comment> findByArticleIdOrderByCreateTimeDesc(Long articleId);

    List<Comment> findByParentIdOrderByCreateTimeAsc(Long parentId);
}
