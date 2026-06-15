package com.example.demo.device_logs;
import com.example.demo.device.DeviceEntity;
import com.example.demo.device.DeviceRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.List;
@Service
public class LogsServiceGetInfoLogs {
    @Autowired
    private LogsRepository logsRepository;
    @Autowired
    private DeviceRepository deviceRepository;
    //implement
    public List<LogsDTO> getInfoLogs(Integer userId){
        //step 1: get id_devices according to id user
        DeviceEntity deviceEntity = deviceRepository.findByUserId(userId).orElseThrow(() -> new RuntimeException("Device not found"));
        String deviceCode = deviceEntity.getDeviceCode();
        List<LogsEntity> logsEntities = new ArrayList<>();
        List<LogsDTO> logsDTOs = new ArrayList<>();
        //step 2: get logs according to device_code
        logsEntities = logsRepository.findAllByDeviceCode(deviceCode);
        for(LogsEntity logsEntity : logsEntities){
            LogsDTO dto = new LogsDTO();
            dto.setId(logsEntity.getId());
            dto.setDeviceCode(logsEntity.getDeviceCode());
            dto.setTemperature(logsEntity.getTemperature());
            dto.setHumidity(logsEntity.getHumidity());
            dto.setSoilmoisture(logsEntity.getSoil_moisture());
            dto.setRecordedAt(logsEntity.getRecordedAt());
            logsDTOs.add(dto);
        }
        return logsDTOs;

    }
}
