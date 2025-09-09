package com.rns.Rabbitmq_Notification_Service.config;

import org.springframework.amqp.core.*;
import org.springframework.amqp.rabbit.connection.ConnectionFactory;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.amqp.support.converter.Jackson2JsonMessageConverter;
import org.springframework.amqp.support.converter.MessageConverter;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitMqConfig {

    @Value("${rabbitmq.queue.name}")
    private String notification_queue;

    @Value("${rabbitmq.exchange.name}")
    private String notification_exchange;

    @Value("${rabbitmq.routing.key.name}")
    private String notification_routing_key;

    @Value("${rabbitmq.queue.json.name}")
    private String notification_json_queue;

    @Value("${rabbitmq.routing.json.key}")
    private String notification_json_routing_key;


    @Bean
    public Queue notificationQueue(){
        return new Queue(notification_queue);
    }

    @Bean
    public Queue notificationJsonQueue(){
        return new Queue(notification_json_queue);
    }

    @Bean
    public TopicExchange exchange(){
        return new TopicExchange(notification_exchange);
    }

    @Bean
    public Binding binding(){
        return BindingBuilder
                .bind(notificationQueue())
                .to(exchange())
                .with(notification_routing_key);
    }

    @Bean
    public Binding JsonBinding(){
        return BindingBuilder
                .bind(notificationJsonQueue())
                .to(exchange())
                .with(notification_json_routing_key);
    }

    @Bean
    public MessageConverter converter(){
        return new Jackson2JsonMessageConverter();
    }

    @Bean
    public AmqpTemplate amqpTemplate(ConnectionFactory connectionFactory){
        RabbitTemplate rabbitTemplate=new RabbitTemplate(connectionFactory);
        rabbitTemplate.setMessageConverter(converter());
        return rabbitTemplate;

    }

}
