package com.newlife.api.repository;

import com.newlife.api.entity.Choice;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface ChoiceRepository extends JpaRepository<Choice, Long> {

    Optional<Choice> findByIdAndEventId(Long id, Long eventId);
}
