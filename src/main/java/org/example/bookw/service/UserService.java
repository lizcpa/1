package org.example.bookw.service;

import org.example.bookw.entity.User;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.Optional;

public interface UserService {

    User register(User user);

    Optional<User> findByUsername(String username);

    User findById(Long id);

    Page<User> findAll(Pageable pageable);

    User update(User user);

    void deleteById(Long id);
}
