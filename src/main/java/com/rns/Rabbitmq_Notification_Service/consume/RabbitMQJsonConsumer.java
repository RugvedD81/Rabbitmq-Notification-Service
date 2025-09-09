package com.rns.Rabbitmq_Notification_Service.consume;

import com.rns.Rabbitmq_Notification_Service.dto.User;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Service;

@Service
public class RabbitMQJsonConsumer {

     private static final Logger logger= LoggerFactory.getLogger(RabbitMQJsonConsumer.class);

     private RabbitTemplate rabbitTemplate;

    public RabbitMQJsonConsumer(RabbitTemplate rabbitTemplate) {
        this.rabbitTemplate = rabbitTemplate;
    }

    @RabbitListener(queues = {"${rabbitmq.queue.json.name}"})
    public void consumeJsonMessage(User user){
        logger.info(String.format("Message received -> %s",user.toString()));
    }
}
