package com.example.demo.device_logs;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;
public interface LogsRepository extends JpaRepository<LogsEntity, Integer> {
    Optional<LogsEntity> findByDeviceCode(String deviceCode);
    List<LogsEntity> findAllByDeviceCode(String deviceCode);
}
