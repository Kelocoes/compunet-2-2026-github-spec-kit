package com.example.demo.repository;

import com.example.demo.model.entity.Role;
import java.util.Optional;
import java.util.List;

public interface IRoleRepository {
    Optional<Role> findByName(String name);
    Role save(Role role);
    Optional<Role> findById(Integer id);
    List<Role> findAll();
}
