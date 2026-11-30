package com.duoc.mpazprobackend.repository;

import com.duoc.mpazprobackend.model.RegistroProgresoEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface RegistroProgresoRepository extends JpaRepository<RegistroProgresoEntity, Long> {
    List<RegistroProgresoEntity> findAllByOrderByIdRegistroDesc();
}