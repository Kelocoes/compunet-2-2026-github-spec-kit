package com.example.demo.repository.jpa;

import com.example.demo.model.entity.Permission;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface JpaPermissionRepository extends JpaRepository<Permission, Integer> {
    Optional<Permission> findByName(String name);
}
