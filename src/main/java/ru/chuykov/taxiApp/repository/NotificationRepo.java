package ru.chuykov.taxiApp.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ru.chuykov.taxiApp.entity.NotificationTask;
import ru.chuykov.taxiApp.entity.enums.TaskStatus;

import java.util.Optional;

public interface NotificationRepo extends JpaRepository<NotificationTask, Long> {
    Optional<NotificationTask> findFirstByStatus(TaskStatus status);
}
