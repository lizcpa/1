package org.example.bookw.service;

import org.example.bookw.entity.Category;

import java.util.List;
import java.util.Optional;

public interface CategoryService {

    Category create(Category category);

    Optional<Category> findById(Long id);

    List<Category> findAll();

    Category update(Category category);

    void deleteById(Long id);
}
