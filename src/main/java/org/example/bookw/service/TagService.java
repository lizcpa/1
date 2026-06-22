package org.example.bookw.service;

import org.example.bookw.entity.Tag;

import java.util.List;
import java.util.Optional;

public interface TagService {

    Tag create(Tag tag);

    Optional<Tag> findById(Long id);

    List<Tag> findAll();

    Tag update(Tag tag);

    void deleteById(Long id);
}
