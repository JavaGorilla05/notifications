package com.example.notifications.kafka;

import com.example.notifications.model.Notification;
import com.example.notifications.repository.NotificationRepository;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
public class NotificationConsumer {
    private final NotificationRepository repository;

    public NotificationConsumer(NotificationRepository repository) {
        this.repository = repository;
    }

    @KafkaListener(topics = "notification-topic", groupId = "notification-group")
    public void consume(Notification notification) {
        try {
            System.out.println("Отправка уведомления: " + notification.getMessage() + " -> " + notification.getRecipient());

            notification.setDelivered(true);
            repository.save(notification);

        } catch (Exception e) {
            System.err.println("Ошибка при отправке уведомления: " + e.getMessage());
        }
    }
}
