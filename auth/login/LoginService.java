package com.example.demo.auth.login;
import com.example.demo.user.UserDTO;
import com.example.demo.user.UserEntity;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class LoginService {
    @Autowired
    private LoginRepository loginRepository;
    public UserDTO login(UserDTO userDTO) {

        //UserEntity userEntity = loginRepository.findByEmail(userDTO.getEmail()).orElseThrow();
        UserEntity userEntity = loginRepository.findByEmail(userDTO.getEmail())
                .orElseThrow(() -> new RuntimeException("Email not found"));
        userDTO.setId(userEntity.getId());
        userDTO.setCreatedAt(userEntity.getCreatedAt());
        return userDTO;
    }
}
