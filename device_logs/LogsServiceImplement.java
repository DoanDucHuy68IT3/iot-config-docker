package com.example.demo.device_logs;

import com.example.demo.device.DeviceDTO;
import com.example.demo.device.DeviceEntity;
import com.example.demo.device.DeviceRepository;
import com.example.demo.environment.Environment;
import com.example.demo.user.UserEntity;
import com.example.demo.user.UserRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.util.UriComponentsBuilder;

import java.time.LocalDateTime;
import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class LogsServiceImplement extends LogsService {
    private final LogsRepository logsRepository;
    private final DeviceRepository deviceRepository;
    private final UserRepository userRepository;
    private final RestTemplate restTemplate = new RestTemplate();

    @Override
    @Transactional
    public LogsDTO processSensorData(LogsDTO dto) {

        DeviceEntity device = deviceRepository.findByDeviceCode(dto.getDeviceCode())
                .orElseThrow(() -> new RuntimeException("Device not found: " + dto.getDeviceCode()));

        LogsEntity logEntity = LogsEntity.builder()
                .deviceCode(device.getDeviceCode())
                .temperature(dto.getTemperature())
                .humidity(dto.getHumidity())
                .soil_moisture(dto.getSoilmoisture())
                .recordedAt(LocalDateTime.now())
                .build();

        logsRepository.save(logEntity);

        sendBlynk(dto);

        return mapToDTO(logEntity);
    }

    @Override
    public String sendBlynk(LogsDTO dto) {

        try {
            DeviceEntity device = deviceRepository.findByDeviceCode(dto.getDeviceCode())
                    .orElseThrow(() -> new RuntimeException("Device not found"));

            Long userId = device.getUserId();

            if (userId == null)
                return "Device chưa có user";

            UserEntity user = userRepository.findById(userId)
                    .orElseThrow(() -> new RuntimeException("User not found"));

            String token = user.getBlynkToken();

            if (token == null || token.isBlank())
                return "Blynk token rỗng";

            String baseUrl = Environment.BLYNK_BASE_URL;

            String urlTemp = UriComponentsBuilder.fromHttpUrl(baseUrl)
                    .queryParam("token", token)
                    .queryParam("V0", dto.getTemperature())
                    .toUriString();

            String urlHumi = UriComponentsBuilder.fromHttpUrl(baseUrl)
                    .queryParam("token", token)
                    .queryParam("V1", dto.getHumidity())
                    .toUriString();
            String urlSoil = UriComponentsBuilder.fromHttpUrl(baseUrl)
                    .queryParam("token", token)
                    .queryParam("V3", dto.getSoilmoisture())
                    .toUriString();

            log.info("URL TEMP: {}", urlTemp);
            log.info("URL HUMI: {}", urlHumi);
            log.info("URL SOIL: {}", urlSoil);

            restTemplate.getForEntity(urlTemp, String.class);
            restTemplate.getForEntity(urlHumi, String.class);
            restTemplate.getForEntity(urlSoil, String.class);

            return "OK";

        } catch (Exception e) {
            log.error("Blynk error: {}", e.getMessage());
            return "ERROR: " + e.getMessage();
        }
    }

    private LogsDTO mapToDTO(LogsEntity entity) {
        LogsDTO dto = new LogsDTO();
        dto.setId(entity.getId());
        dto.setDeviceCode(entity.getDeviceCode());
        dto.setTemperature(entity.getTemperature());
        dto.setHumidity(entity.getHumidity());
        dto.setSoilmoisture(entity.getSoil_moisture());
        dto.setRecordedAt(entity.getRecordedAt());
        return dto;
    }

}