package com.example.demo.service;

import com.example.demo.dto.AuthRequest;
import com.example.demo.entity.User;
import com.example.demo.entity.UserProfile;
import com.example.demo.repository.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class AuthService {

    private final UserRepository userRepository;
    private final JwtService jwtService;

    public AuthService(UserRepository userRepository, JwtService jwtService) {
        this.userRepository = userRepository;
        this.jwtService = jwtService;
    }

    @Transactional
    public String register(AuthRequest request) {
        if (userRepository.findByUsername(request.getUsername()).isPresent()) {
            throw new RuntimeException("該使用者名稱已被註冊！");
        }

        User user = new User();
        user.setUsername(request.getUsername());
        user.setPassword(request.getPassword());
        user.setEmail(request.getEmail());
        user.setRole(request.getRole());
        
        user.setEnabled(true); 
        user.setPaid(false); 

        UserProfile profile = new UserProfile();
        profile.setFullName(request.getFullName());
        user.setUserProfile(profile);

        userRepository.save(user);
        return "註冊成功！";
    }

    public String login(AuthRequest request) {
        User user = userRepository.findByUsername(request.getUsername())
                .orElseThrow(() -> new RuntimeException("找不到該使用者！"));

        if (!user.getPassword().equals(request.getPassword())) {
            throw new RuntimeException("密碼錯誤！");
        }

        if (!user.isEnabled()) {
            throw new RuntimeException("您的帳號已被管理員停權，無法登入！");
        }

        return jwtService.generateToken(user.getUsername(), user.getRole(), user);
    }
}