package com.example.demo.repository.impl;

import com.example.demo.model.entity.Permission;
import com.example.demo.repository.IPermissionRepository;
import com.example.demo.repository.jpa.JpaPermissionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
@RequiredArgsConstructor
public class PermissionRepositoryImpl implements IPermissionRepository {

    private final JpaPermissionRepository jpaPermissionRepository;

    @Override
    public Optional<Permission> findByName(String name) {
        return jpaPermissionRepository.findByName(name);
    }

    @Override
    public Permission save(Permission permission) {
        return jpaPermissionRepository.save(permission);
    }

    @Override
    public Optional<Permission> findById(Integer id) {
        return jpaPermissionRepository.findById(id);
    }

    @Override
    public List<Permission> findAll() {
        return jpaPermissionRepository.findAll();
    }
}
