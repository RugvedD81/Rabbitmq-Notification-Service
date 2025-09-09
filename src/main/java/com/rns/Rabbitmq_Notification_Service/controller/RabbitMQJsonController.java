package com.rns.Rabbitmq_Notification_Service.controller;

import com.rns.Rabbitmq_Notification_Service.dto.User;
import com.rns.Rabbitmq_Notification_Service.producer.NotificationJsonProducer;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class RabbitMQJsonController {

    private NotificationJsonProducer notificationJsonProducer;

    public RabbitMQJsonController(NotificationJsonProducer notificationJsonProducer) {
        this.notificationJsonProducer = notificationJsonProducer;
    }

    @PostMapping("/publish")
    public ResponseEntity<String> sendJsonMessage(@RequestBody User user){
        notificationJsonProducer.sendJsonMessage(user);
        return ResponseEntity.ok("The message is sent to RabbitMq");
    }
}
