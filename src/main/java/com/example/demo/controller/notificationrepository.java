package com.example.demo.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.demo.models.notifications;
import com.example.demo.models.users;
import com.example.demo.models.adminusers;
import com.example.demo.services.notificationsservice;

@RestController
@RequestMapping("/api/notifications")
public class notificationrepository {

    private final notificationsservice notificationsService;

    public notificationrepository(notificationsservice notificationsService) {
        this.notificationsService = notificationsService;
    }

    // 1️⃣ Save notification
    @PostMapping("/save")
    public ResponseEntity<notifications> saveNotification(
            @RequestBody notifications notification) {

        return ResponseEntity.ok(
                notificationsService.saveNotification(notification)
        );
    }

    // 2️⃣ Get all notifications
    @GetMapping("/all")
    public ResponseEntity<List<notifications>> getAllNotifications() {
        return ResponseEntity.ok(
                notificationsService.getAllNotifications()
        );
    }

    // 3️⃣ Get notifications for a user
    @GetMapping("/user/{userId}")
    public ResponseEntity<List<notifications>> getUserNotifications(
            @PathVariable Integer userId) {

        users user = new users();
        user.setId(userId);

        return ResponseEntity.ok(
                notificationsService.getUserNotifications(user)
        );
    }

    // 4️⃣ Get notifications for admin
    @GetMapping("/admin/{adminId}")
    public ResponseEntity<List<notifications>> getAdminNotifications(
            @PathVariable Integer adminId) {

        adminusers admin = new adminusers();
        admin.setId(adminId);

        return ResponseEntity.ok(
                notificationsService.getAdminNotifications(admin)
        );
    }

    // 5️⃣ Mark notification as read
    @PutMapping("/{id}/read")
    public ResponseEntity<notifications> markAsRead(
            @PathVariable Integer id) {

        return ResponseEntity.ok(
                notificationsService.markAsRead(id)
        );
    }
}
