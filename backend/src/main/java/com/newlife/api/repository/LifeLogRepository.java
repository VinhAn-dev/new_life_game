package com.newlife.api.repository;

import com.newlife.api.entity.LifeLog;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface LifeLogRepository extends JpaRepository<LifeLog, Long> {

    List<LifeLog> findByCharacterIdOrderByIdAsc(Long characterId);
}
