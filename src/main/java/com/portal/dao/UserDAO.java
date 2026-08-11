package com.portal.dao;

import com.portal.entity.User;

import java.util.List;
import java.util.Optional;

public interface UserDAO {

    // Create
    User save(User user);

    // Update
    User update(User user);

    // Delete
    boolean delete(Long id);

    // Read
    Optional<User> findById(Long id);

    Optional<User> findByEmail(String email);

    List<User> findAll();

    List<User> search(String keyword);

    boolean existsByEmail(String email);

}