package com.example.demo.repository;

import com.example.demo.model.entity.User;
import java.util.Optional;
import java.util.List;

public interface IUserRepository {
    Optional<User> findByUsername(String username);
    Optional<User> findByEmail(String email);
    Optional<User> findByUsernameOrEmail(String username, String email);
    User save(User user);
    Optional<User> findById(Integer id);
    List<User> findAll();
    void deleteById(Integer id);
}
