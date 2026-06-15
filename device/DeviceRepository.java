package com.example.demo.device;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface DeviceRepository extends JpaRepository<DeviceEntity, Long> {
    Optional<DeviceEntity> findByDeviceCode(String deviceCode);
    Optional<DeviceEntity> findByUserId(Integer userId);

}