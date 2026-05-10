package ru.chuykov.taxiApp.repository;

import jakarta.persistence.LockModeType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import ru.chuykov.taxiApp.entity.Driver;
import ru.chuykov.taxiApp.entity.enums.DriverStatus;

import java.util.Optional;

public interface DriverRepo extends JpaRepository<Driver, Long> {
    Optional<Driver> findByEmailAndPassword(String email, String password);
    @Lock(LockModeType.PESSIMISTIC_WRITE)
    Optional<Driver> findFirstByStatus(DriverStatus status);
}
