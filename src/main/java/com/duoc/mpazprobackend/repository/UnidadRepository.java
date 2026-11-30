package com.duoc.mpazprobackend.repository;

import com.duoc.mpazprobackend.model.UnidadEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface UnidadRepository extends JpaRepository<UnidadEntity, Long> {
    List<UnidadEntity> findByEstado(String estado);
}