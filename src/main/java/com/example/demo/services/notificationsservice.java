package com.example.demo.services;

import com.example.demo.models.notifications;
import com.example.demo.models.users;
import com.example.demo.models.adminusers;

import java.util.List;

public interface notificationsservice {

    notifications saveNotification(notifications notification);

    List<notifications> getAllNotifications();

    List<notifications> getUserNotifications(users user);

    List<notifications> getAdminNotifications(adminusers admin);

    notifications markAsRead(Integer id);
}
