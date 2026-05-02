package com.example.demo.repository.impl;

import com.example.demo.model.entity.Role;
import com.example.demo.repository.IRoleRepository;
import com.example.demo.repository.jpa.JpaRoleRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
@RequiredArgsConstructor
public class RoleRepositoryImpl implements IRoleRepository {

    private final JpaRoleRepository jpaRoleRepository;

    @Override
    public Optional<Role> findByName(String name) {
        return jpaRoleRepository.findByName(name);
    }

    @Override
    public Role save(Role role) {
        return jpaRoleRepository.save(role);
    }

    @Override
    public Optional<Role> findById(Integer id) {
        return jpaRoleRepository.findById(id);
    }

    @Override
    public List<Role> findAll() {
        return jpaRoleRepository.findAll();
    }
}
