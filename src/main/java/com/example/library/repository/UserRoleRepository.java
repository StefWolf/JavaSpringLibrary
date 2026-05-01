package com.example.library.repository;

import com.example.library.model.UsuarioRole;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserRoleRepository extends JpaRepository<UsuarioRole, Integer> {

    Optional<UsuarioRole> findByName(String name);
}