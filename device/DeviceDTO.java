package com.example.demo.device;

import lombok.Data;
import java.time.LocalDateTime;

@Data
public class DeviceDTO {
    private String deviceCode;
    private Long userId;
    private String name;
    private LocalDateTime createdAt;
}