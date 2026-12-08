package com.newlife.api.repository;

import com.newlife.api.entity.Event;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface EventRepository extends JpaRepository<Event, Long> {

    @Query("SELECT DISTINCT e FROM Event e LEFT JOIN FETCH e.choices WHERE :age BETWEEN e.minAge AND e.maxAge")
    List<Event> findByAgeWithChoices(@Param("age") int age);
}
