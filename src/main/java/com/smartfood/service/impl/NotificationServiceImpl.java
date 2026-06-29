package com.smartfood.service.impl;

import com.smartfood.entity.FoodListing;
import com.smartfood.entity.Notification;
import com.smartfood.entity.User;
import com.smartfood.repository.NotificationRepository;
import com.smartfood.service.NotificationService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class NotificationServiceImpl
        implements NotificationService {

    private final NotificationRepository repository;

    @Override
    public void createNotification(User user,
                                   String title,
                                   String message,
                                   FoodListing food) {

        Notification notification = Notification.builder()

                .user(user)

                .title(title)

                .message(message)

                .food(food)

                .read(false)

                .createdAt(LocalDateTime.now())

                .build();

        repository.save(notification);

    }

    @Override
    public List<Notification> getNotifications(User user) {

        return repository.findByUserOrderByCreatedAtDesc(user);

    }

    @Override
    public List<Notification> getUnreadNotifications(User user) {

        return repository.findByUserAndReadFalseOrderByCreatedAtDesc(user);

    }

    @Override
    public long getUnreadCount(User user) {

        return repository.countByUserAndReadFalse(user);

    }

    @Override
    public void markAllAsRead(User user) {

        List<Notification> notifications =
                repository.findByUserAndReadFalseOrderByCreatedAtDesc(user);

        notifications.forEach(notification ->
                notification.setRead(true));

        repository.saveAll(notifications);

    }

}