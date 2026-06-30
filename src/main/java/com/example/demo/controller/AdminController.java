package com.example.demo.controller;

import com.example.demo.annotation.MonitorCrud;
import com.example.demo.service.AdminService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.Map;

@RestController
@RequestMapping("/api/admin")
public class AdminController {

    private final AdminService adminService;

    public AdminController(AdminService adminService) {
        this.adminService = adminService;
    }

    @GetMapping("/users")
    public ResponseEntity<?> getAllUsers() {
        // 呼叫 adminService 撈出 users 資料表的所有資料
        return ResponseEntity.ok(adminService.getAllUsers());
    }

    @PutMapping("/user/{id}/status")
    public ResponseEntity<?> changeStatus(@PathVariable Long id, @RequestParam boolean enabled) {
        String msg = adminService.updateUserStatus(id, enabled);
        return ResponseEntity.ok(Map.of("message", msg));
    }

    @MonitorCrud
    @PutMapping("/user/{id}/approve-payment")
    public ResponseEntity<?> approvePayment(@PathVariable Long id) {
        String msg = adminService.approvePayment(id);
        return ResponseEntity.ok(Map.of("message", msg));
    }
}