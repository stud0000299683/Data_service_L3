package ru.chamortsev.data.service.data;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface UserEventRepository extends JpaRepository<UserEvent, Long> {
    List<UserEvent> findAllByOrderByEventTimeDesc();
}