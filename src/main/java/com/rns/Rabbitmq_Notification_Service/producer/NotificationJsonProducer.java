package com.rns.Rabbitmq_Notification_Service.producer;

import com.rns.Rabbitmq_Notification_Service.dto.User;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service
public class NotificationJsonProducer {

    @Value("${rabbitmq.exchange.name}")
    private String exchange;

    @Value("${rabbitmq.routing.json.key}")
    private String notification_json_queue;

    private static final Logger logger= LoggerFactory.getLogger(NotificationJsonProducer.class);

    private RabbitTemplate rabbitTemplate;

    public NotificationJsonProducer(RabbitTemplate rabbitTemplate) {
        this.rabbitTemplate = rabbitTemplate;
    }

    public void sendJsonMessage(User user){
        logger.info(String.format("Message sent to RabbitMQ",user.toString()));
        rabbitTemplate.convertAndSend(exchange,notification_json_queue,user);
    }

}
