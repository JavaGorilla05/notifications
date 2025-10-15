package com.example.notifications.service;

import com.example.notifications.model.Notification;
import com.example.notifications.repository.NotificationRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

@Service
@Transactional
public class NotificationService {
    private final NotificationRepository repository;
    private final KafkaProducerService kafkaProducer;

    public NotificationService(NotificationRepository repository, KafkaProducerService kafkaProducer) {
        this.repository = repository;
        this.kafkaProducer = kafkaProducer;
    }

    public Notification createAndSend(String recipient, String message, String type) {
        Notification notification = new Notification();
        notification.setRecipient(recipient);
        notification.setMessage(message);
        notification.setType(type);
        notification = repository.save(notification);

        kafkaProducer.sendNotification(notification);
        return notification;
    }
}
