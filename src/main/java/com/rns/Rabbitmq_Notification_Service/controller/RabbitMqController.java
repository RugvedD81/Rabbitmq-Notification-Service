package com.rns.Rabbitmq_Notification_Service.controller;

import com.rns.Rabbitmq_Notification_Service.producer.NotificationProducer;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class RabbitMqController {

    private NotificationProducer notificationProducer;

    public RabbitMqController(NotificationProducer notificationProducer) {
        this.notificationProducer = notificationProducer;
    }

    @GetMapping("/publish")
    public ResponseEntity<String> sendingMessages(@RequestParam("message") String message){
        notificationProducer.sendMessages(message);
        return ResponseEntity.ok("The message has sent to RabbitMQ");
    }
}
