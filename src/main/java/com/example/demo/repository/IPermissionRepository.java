package com.example.demo.repository;

import com.example.demo.model.entity.Permission;
import java.util.Optional;
import java.util.List;

public interface IPermissionRepository {
    Optional<Permission> findByName(String name);
    Permission save(Permission permission);
    Optional<Permission> findById(Integer id);
    List<Permission> findAll();
}
