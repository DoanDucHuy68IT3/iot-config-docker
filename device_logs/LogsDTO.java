package com.example.demo.device_logs;
import lombok.Data;
import java.time.LocalDateTime;
@Data
public class LogsDTO {
    private Long id;
    private String deviceCode;
    private Double temperature;
    private Double humidity;
    private Double soilmoisture;
    private LocalDateTime recordedAt;
}
