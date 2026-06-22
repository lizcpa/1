package org.example.bookw.service.impl;

import lombok.RequiredArgsConstructor;
import org.example.bookw.entity.Tag;
import org.example.bookw.repository.TagRepository;
import org.example.bookw.service.TagService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class TagServiceImpl implements TagService {

    private final TagRepository tagRepository;

    @Override
    @Transactional
    public Tag create(Tag tag) {
        if (tagRepository.existsByName(tag.getName())) {
            throw new RuntimeException("标签已存在");
        }
        return tagRepository.save(tag);
    }

    @Override
    public Optional<Tag> findById(Long id) {
        return tagRepository.findById(id);
    }

    @Override
    public List<Tag> findAll() {
        return tagRepository.findAll();
    }

    @Override
    @Transactional
    public Tag update(Tag tag) {
        Tag existing = tagRepository.findById(tag.getId())
                .orElseThrow(() -> new RuntimeException("标签不存在"));
        if (tag.getName() != null) {
            existing.setName(tag.getName());
        }
        return tagRepository.save(existing);
    }

    @Override
    @Transactional
    public void deleteById(Long id) {
        tagRepository.deleteById(id);
    }
}
