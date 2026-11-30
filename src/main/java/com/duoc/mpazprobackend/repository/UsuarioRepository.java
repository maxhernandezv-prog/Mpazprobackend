package com.duoc.mpazprobackend.repository;

import com.duoc.mpazprobackend.model.UsuarioEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface UsuarioRepository extends JpaRepository<UsuarioEntity, Long> {
    Optional<UsuarioEntity> findByCorreoIgnoreCase(String correo);
}