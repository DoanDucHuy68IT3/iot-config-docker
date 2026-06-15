package com.example.demo.device_logs;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.http.HttpResponse;
import java.util.List;

@CrossOrigin("*")
@RestController
@RequestMapping("/api/device-logs")

public class LogsController {
    @Autowired
    private LogsServiceImplement logsService;
    @Autowired
    private LogsServiceGetInfoLogs logsServiceGetInfoLogs;
    @GetMapping("/info")
    public ResponseEntity<List<LogsDTO>> info(@RequestParam Integer id_user) {
        System.out.println("CALL INFO: " + id_user);
        List<LogsDTO> dtoList = logsServiceGetInfoLogs.getInfoLogs(id_user);
        return ResponseEntity.ok(dtoList);
    }

    @PostMapping("/logs")
    public ResponseEntity<LogsDTO> receiveSensorData(@RequestBody LogsDTO dto) {
        if (dto == null) {
            return ResponseEntity.badRequest().build();
        }
        LogsDTO result = logsService.processSensorData(dto);
        return ResponseEntity.ok(result);
    }
}