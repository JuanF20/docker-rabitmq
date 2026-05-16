package com.example.rabbitdemo.service;

import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Service;

import com.example.rabbitdemo.config.RabbitConfig;

@Service
public class MessageService {

    private final RabbitTemplate rabbitTemplate;

    public MessageService(RabbitTemplate rabbitTemplate) {
        this.rabbitTemplate = rabbitTemplate;
    }

    public void sendMessage(String message) {

        rabbitTemplate.convertAndSend(
                RabbitConfig.QUEUE,
                message
        );

        System.out.println("Mensaje enviado: " + message);
    }

    @RabbitListener(queues = RabbitConfig.QUEUE)
    public void receiveMessage(String message) {

        System.out.println("Mensaje recibido: " + message);
    }
}