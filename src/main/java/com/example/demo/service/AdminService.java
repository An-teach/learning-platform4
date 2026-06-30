package com.example.demo.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.demo.entity.User;
import com.example.demo.repository.UserRepository;

@Service
public class AdminService {

    private final UserRepository userRepository;

    public AdminService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    /**
     * 用戶管理：實作停權/啟用功能
     */
    @Transactional
    public String updateUserStatus(Long userId, boolean enabled) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("找不到該用戶！"));
        user.setEnabled(enabled);
        userRepository.save(user);
        return "用戶 [" + user.getUsername() + "] 狀態已更新為: " + (enabled ? "啟用" : "停權");
    }

    @Transactional
    public String approvePayment(Long userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("找不到該用戶！"));
        user.setPaid(true);
        userRepository.save(user);
        return "用戶 [" + user.getUsername() + "] 金流審核通過，已開通選課權限！";
    }
    
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }
}