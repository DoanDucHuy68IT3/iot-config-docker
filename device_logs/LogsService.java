package com.example.demo.device_logs;

import java.util.List;

public abstract class LogsService {
    public abstract LogsDTO processSensorData(LogsDTO dto);
    public abstract String sendBlynk(LogsDTO dto);
}