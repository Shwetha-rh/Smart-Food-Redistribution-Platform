package com.smartfood.service;

import com.smartfood.entity.Notification;
import com.smartfood.entity.User;
import com.smartfood.entity.FoodListing;

import java.util.List;

public interface NotificationService {

    void createNotification(
            User user,
            String title,
            String message,
            FoodListing food
    );

    List<Notification> getNotifications(User user);

    List<Notification> getUnreadNotifications(User user);

    long getUnreadCount(User user);

    void markAllAsRead(User user);

}