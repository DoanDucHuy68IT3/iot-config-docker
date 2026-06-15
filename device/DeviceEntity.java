package com.example.demo.device;
import com.example.demo.user.UserEntity;
import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Table(name = "devices")
public class DeviceEntity {
    @Id
    @Column(name = "device_code") // primary key
    private String deviceCode;
    @Column(name = "user_id")
    private Long userId;
    @Column(name = "name")
    private String name;
    @Column(name = "created_at")
    private LocalDateTime recordedAt;
}